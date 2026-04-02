import 'package:flutter/foundation.dart';
import '../models/book_model.dart';
import '../services/mock_data_service.dart';

/// ViewModel for the Home screen.
///
/// Loads the full book list via [MockDataService] and exposes filtered
/// lists per category for the UI to consume.
class HomeViewModel extends ChangeNotifier {
  final MockDataService _dataService;

  HomeViewModel({MockDataService? dataService})
      : _dataService = dataService ?? MockDataService.instance {
    loadBooks();
  }

  // ── State ──────────────────────────────────────────────────────────────────

  List<BookModel> _allBooks = [];
  bool _isLoading = false;
  String? _errorMessage;
  String _selectedCategory = 'ሁሉም';

  // ── Getters ────────────────────────────────────────────────────────────────

  bool get isLoading => _isLoading;
  String? get errorMessage => _errorMessage;
  String get selectedCategory => _selectedCategory;

  List<BookModel> get allBooks => _allBooks;

  List<String> get categories {
    final cats = _allBooks
        .map((b) => b.category ?? 'ሌሎች')
        .toSet()
        .toList();
    return ['ሁሉም', ...cats];
  }

  List<BookModel> get filteredBooks {
    if (_selectedCategory == 'ሁሉም') return _allBooks;
    return _allBooks
        .where((b) => (b.category ?? 'ሌሎች') == _selectedCategory)
        .toList();
  }

  // ── Actions ────────────────────────────────────────────────────────────────

  Future<void> loadBooks() async {
    _isLoading = true;
    _errorMessage = null;
    notifyListeners();

    try {
      _allBooks = await _dataService.getBooks();
    } catch (e) {
      _errorMessage = 'መጽሐፎቹን ማምጣት አልተቻለም። እባክዎ እንደገና ይሞክሩ።';
    } finally {
      _isLoading = false;
      notifyListeners();
    }
  }

  void selectCategory(String category) {
    if (_selectedCategory == category) return;
    _selectedCategory = category;
    notifyListeners();
  }
}
