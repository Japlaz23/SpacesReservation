# SpaceBooking — Pràctica d'Arquitectura UI, ViewModel i Navigation en Jetpack Compose

## 1. Objectiu de la Pràctica

Desenvolupar una aplicació Android en **Jetpack Compose** per a la gestió i reserva d'espais (sales d'estudi o pistes esportives). L'objectiu és consolidar l'arquitectura **UDF (Unidirectional Data Flow)** vista a classe, escalant la gestió d'estat des de camps individuals cap a **llistes dinàmiques immutables**, filtres i navegació entre múltiples pantalles separant l'origen de dades mitjançant un **Repositori Fake** en memòria.

## 2. Arquitectura i Requisits Tècnics Obligatoris

El projecte ha de respectar les següents regles arquitectòniques:

1. **Capa de Dades (Fake Repository):** Les dades inicials (espais, franges horàries i reserves precargades) no han d'estar escrites directament dins el `ViewModel`. Cal implementar una classe o `object` `FakeBookingRepository` que mantingui les llistes inicialitzades en memòria i exposi mètodes per consultar, filtrar, afegir i eliminar reserves.

2. **Estat Únic i Reactiu:** Tota la informació de la interfície s'ha de centralitzar en un `BookingUiState` exposat mitjançant `StateFlow` des del `ViewModel` i observat a les pantalles amb `collectAsStateWithLifecycle()`.

3. **Immutabilitat:** No es permet l'ús de llistes mutables (`mutableStateListOf` o `ArrayList` modificats directament) dins l'estat exposat a la UI. Totes les actualitzacions s'han de fer mitjançant `_uiState.update { it.copy(...) }`.

4. **Desacoblament de Navegació:** El `ViewModel` **mai** ha de rebre el `NavController` com a paràmetre ni executar navegacions directament. Les pantalles rebran lambdes (`onNavigateToDetail`, `onBack`, etc.) definides a `Navigation.kt`.

5. **Rutes Tipades:** Totes les rutes s'han de definir mitjançant una `sealed class Routes` (evitant cadenes de text soltes als `navigate()`).

6. **Sense lògica de negoci a la UI:** Els `Composable` no han de contenir lògica de validació ni filtratge; únicament pinten el `uiState` i notifiquen esdeveniments al `ViewModel`.

## 3. Flux de Dades amb el Repositori Fake

La pantalla (`UI`) **mai** accedeix directament al `FakeBookingRepository`. El `BookingViewModel` actua com a únic intermediari: consulta les llistes del repositori, transforma la informació i emet un nou `BookingUiState` cap a la interfície.

```mermaid
sequenceDiagram
    participant UI as Pantalla (Composable)
    participant VM as BookingViewModel
    participant Repo as FakeBookingRepository

    Note over VM,Repo: 1. Inicialització (Bloc init del ViewModel)
    VM->>Repo: getSpaces() / getBookings()
    Repo-->>VM: Retorna còpia de les llistes inicials
    VM->>VM: _uiState.update { it.copy(...) }
    VM-->>UI: Emissió inicial via StateFlow

    Note over UI,Repo: 2. Exemple de consulta o acció (ex. Confirmar o Cancel·lar reserva)
    UI->>VM: Crida funció d'esdeveniment (ex. onConfirmBooking())
    VM->>Repo: addBooking(novaReserva) / removeBooking(id)
    Repo->>Repo: Actualitza llista interna en memòria
    VM->>Repo: getBookings() (obté llista actualitzada)
    Repo-->>VM: Retorna nova llista immutable
    VM->>VM: _uiState.update { it.copy(bookings = ...) }
    VM-->>UI: Recomposició automàtica de les pantalles afectades
```

* **Nota de disseny:** El `FakeBookingRepository` manté les llistes privades en memòria i els seus mètodes de consulta retornen còpies immutables (`toList()`), garantint que el `ViewModel` rebi sempre una fotografia neta de les dades per actualitzar el `StateFlow`.

## 4. Estructura de Carpetes Recomanada

El projecte ha de seguir una organització neta per capes i funcionalitats dins el paquet principal:

```text
com.example.spacebooking
├── MainActivity.kt                  # Punt d'entrada: configura Scaffold i crida a Navigation()
├── data/
│   └── FakeBookingRepository.kt     # Conté les llistes inicialitzades en memòria i els mètodes CRUD
├── model/
│   ├── Space.kt                     # Model de dades de l'espai (id, nom, categoria, capacitat, preuHora)
│   └── Booking.kt                   # Model de dades de la reserva (id, spaceId, spaceName, hora, titular, assistents)
└── ui/
    ├── navigation/
    │   ├── Routes.kt                # Sealed class amb les rutes de totes les pantalles
    │   └── Navigation.kt            # Conté NavController, NavHost i el ViewModel compartit
    ├── screen/
    │   ├── spaces/
    │   │   ├── SpacesListScreen.kt  # Pantalla 1: Llistat i cerca d'espais
    │   │   └── SpaceDetailScreen.kt # Pantalla 2: Detall de l'espai i selecció de franja horària
    │   └── bookings/
    │       ├── BookingFormScreen.kt # Pantalla 3: Formulari de reserva i validació
    │       └── MyBookingsScreen.kt  # Pantalla 4: Llistat i cancel·lació de reserves actives
    ├── viewmodel/
    │   └── BookingViewModel.kt      # Es comunica amb el repositori i exposa StateFlow<BookingUiState>
    └── theme/                       # Color.kt, Theme.kt, Type.kt
```

## 5. Dades Inicials (`FakeBookingRepository`)

La classe `FakeBookingRepository` ha d'inicialitzar en memòria:

* **Un mínim de 5 espais variats** (per exemple: *Pista Pàdel Cristall*, *Pista Pàdel Mur*, *Sala Estudi Silenciosa*, *Sala Reunions A*, *Laboratori Multimèdia*), cadascun amb la seva categoria (`Esport` / `Estudi`), capacitat màxima de persones i preu per hora.

* **Un llistat de franges horàries fixes** disponibles per a cada espai (per exemple: `09:00`, `10:00`, `11:00`, `12:00`, `16:00`, `17:00`, `18:00`).

* **Almenys 2 reserves precargades** des de l'inici per comprovar que les hores ocupades es bloquegen correctament i que la pantalla de reserves mostra dades només obrir l'app.

## 6. Especificació Funcional per Pantalles

### Pantalla 1: Catàleg d'Espais (`SpacesListScreen`)

* **Capçalera:** Títol de l'aplicació i un botó visible per navegar a **Les Meves Reserves** (mostrant opcionalment el nombre de reserves actives).

* **Cercador:** Un `OutlinedTextField` que permeti filtrar els espais per nom en temps real (ignorant majúscules/minúscules).

* **Llistat (`LazyColumn`):** Mostra les targetes amb la informació de cada espai (nom, categoria, aforament màxim i preu/hora).

* **Acció:** En prémer sobre un espai, es guarda la seva selecció a l'estat i es navega a `SpaceDetailScreen`.

### Pantalla 2: Detall i Selecció d'Hora (`SpaceDetailScreen`)

* **Informació:** Mostra tots els detalls de l'espai seleccionat.

* **Selector de Franges Horàries:** Mostra els botons corresponents a les hores del dia.

    * **Regla de disponibilitat:** Si ja existeix una reserva activa per a aquest mateix espai i aquesta mateixa hora, el botó ha d'aparèixer **deshabilitat** (`enabled = false`) indicant que està ocupada.

    * En prémer una hora lliure, queda marcada com a seleccionada.

* **Navegació:**

    * Botó **Continuar** (habilitat només si hi ha una hora seleccionada) que navega a `BookingFormScreen`.

    * Botó **Tornar** (`popBackStack()`).

### Pantalla 3: Formulari de Confirmació (`BookingFormScreen`)

* **Resum:** Mostra el nom de l'espai, l'hora escollida i el preu.

* **Camps del formulari (amb validació al `BookingViewModel`):**

    * **Nom del titular:** Camp de text obligatori (no pot estar buit ni contenir només espais).

    * **Nombre d'assistents:** Camp numèric (`KeyboardType.Number`). Ha de validar que sigui un nombre enter més gran que `0` i **menor o igual a la capacitat màxima** de l'espai seleccionat.

    * Si algun camp no és vàlid en prémer confirmar, s'ha d'activar l'estat d'error (`isError = true`) i mostrar-se un missatge explicatiu a `supportingText`.

* **Acció de Confirmar:** Si les dades són vàlides, crea la nova reserva a través del `FakeBookingRepository`, actualitza l'estat del `ViewModel`, neteja els camps del formulari i navega a `MyBookingsScreen`.

### Pantalla 4: Les Meves Reserves (`MyBookingsScreen`)

* **Llistat (`LazyColumn`):** Mostra totes les reserves actives amb el nom de l'espai, l'hora reservada, el titular i el nombre d'assistents.

* **Estat buit:** Si no hi ha cap reserva activa, s'ha de mostrar un missatge informatiu indicant que no existeixen reserves.

* **Cancel·lació:** Cada targeta ha d'incloure un botó **Cancel·lar Reserva**. En prémer-lo, s'elimina del repositori i **aquesta franja horària torna a quedar lliure automàticament** a `SpaceDetailScreen`.

* **Navegació:** Botó per tornar al catàleg d'espais.

## 7. Ampliació Voluntària (Nivell Avançat de Navegació)

Per a qui completi els requisits obligatoris i vulgui aprofundir en arquitectura escalable, es proposa refactoritzar el sistema de navegació aplicant **Grafs Anidats amb `NavGraphBuilder`** i gestió avançada del *BackStack*:

1. **Modularització del Graf (`NavGraphBuilder`):**

    * Dividir `Navigation.kt` en dues funcions d'extensió independents: `NavGraphBuilder.spacesGraph(navController)` i `NavGraphBuilder.bookingsGraph(navController)`.

    * Agrupar les pantalles dins de subgrafs utilitzant el bloc `navigation(startDestination = ..., route = ...)`.

2. **Pas d'Arguments per Ruta:**

    * Eliminar `selectedSpace` del `BookingUiState` global i passar el `spaceId` com a argument tipat a la ruta (`space_detail/{spaceId}`), recuperant-lo mitjançant `backStackEntry.arguments` i consultant l'espai al `FakeBookingRepository`.

3. **Neteja de l'Historial (`popUpTo`):**

    * Configurar la navegació després de confirmar una reserva `BookingFormScreen` utilitzant `popUpTo` per netejar la pila de navegació intermèdia. D'aquesta manera, si l'usuari prem el botó físic/gest **Enrere** del dispositiu des de `MyBookingsScreen`, tornarà directament al catàleg inicial sense passar de nou pel formulari ja enviat ni per la selecció d'hora.

4. **Interceptació del botó Enrere (`BackHandler`):**

    * A `BookingFormScreen`, interceptar el gest de tornar enrere quan l'usuari ja hagi escrit dades al formulari per mostrar un `AlertDialog` preguntant si vol descartar la reserva en curs.