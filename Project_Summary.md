# Amharic Literature Reader

A Flutter-based mobile application explicitly designed to provide a rich, highly resilient, and responsive reading experience for classic Amharic literature. 

---

## 🏗️ Architecture

This application strictly adheres to the **MVVM (Model-ViewModel-View)** structural design pattern to ensure pure separation between business logic, data boundaries, and dynamic UI elements.

- **Models**: Directly encapsulate and serialize atomic data units (`BookModel`, `BookmarkModel`, `ReaderSettingsModel`). Implemented independently of logic to parse offline or server JSON data securely.
- **ViewModels**: Powered by the `ChangeNotifier` protocol. These classes act as the middleman (e.g., `HomeViewModel`, `ReaderViewModel`, `BookmarkViewModel`), pulling models, mutating their properties algorithmically contextually, and immediately rebinding reactive UI trees.
- **Views**: The UI layer cleanly defined inside `lib/views`. Composed of modular `StatelessWidgets` observing ViewModels synchronously.
- **Services**: External data gateways securely partitioned away from UI widgets. `MockDataService` operates asynchronously to simulate fetching heavy text models.

---

## 🛠️ Libraries Used

1. **`provider: ^6.1.2`**
   - **Role**: Foundational state routing system.
   - **Implementation**: Used cleanly at the top of the tree alongside `ChangeNotifierProvider` bindings. Allows asynchronous theme updates, user preference swaps, and rapid list re-filtering without the need for anti-pattern global prop-drilling.

2. **`shared_preferences: ^2.2.3`**
   - **Role**: Persistent local database configuration.
   - **Implementation**: Deployed directly inside `BookmarkViewModel`'s state cycle. Securely JSON-serializes users' quotes, book page markings, and timestamps asynchronously to the device memory—securing that settings survive full system restarts.

---

## 🇪🇹 Amharic-Specific Implementations

Building software localized for the Horn of Africa presents two major engineering blockers around styling and indexing. We handled this system effectively:

### 1. Typography (Ge'ez Script Rendering)
Ge'ez software layouts organically experience "kerning" failures and character missing-glyph block glitches if localized styling isn't correctly pre-empted.
- The `AbyssinicaSIL` custom TTF family maps exactly against the Unicode block `1200..137F`, which properly renders Ge'ez syllables accurately. 
- Integrated a high-quality explicit **Noto Serif Ethiopic Bold** counterpart to act structurally in locations like the Detail View boundaries where heavy weighting is paramount over standard syntax.

### 2. Search & Homophone Normalization
Translating Amharic audio to letters yields multiple correctly spelled duplicates depending on a user's geographical dialect or keyboard mapping. 
- We built the **`AmharicUtils.normalize()`** handler running inside `lib/utils/amharic_utils.dart`.
- Using regex interpolation blockings, this maps the 7 visual derivatives of Ge'ez homophones—like the **'Ha' family** (ሐ, ኀ, ኸ -> ሀ), **'Sa' family** (ሠ -> ሰ), **'A' family** (ዐ -> አ), and the **'Tse' family** (ፀ -> ጸ)—down to single atomic representation paths.
- Consequently, search inputs are fundamentally stripped of linguistic biases allowing for dynamic fuzzy match generation across thousands of string documents natively.
