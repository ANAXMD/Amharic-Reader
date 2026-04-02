import 'package:flutter/material.dart';
import 'package:share_plus/share_plus.dart';
import '../models/book_model.dart';
import '../services/mock_data_service.dart';

/// ViewModel for the Book Details screen.
class BookDetailViewModel extends ChangeNotifier {
  final MockDataService _dataService;

  BookDetailViewModel({MockDataService? dataService})
      : _dataService = dataService ?? MockDataService.instance;

  // ── State ──────────────────────────────────────────────────────────────────

  BookModel? _book;
  bool _isLoading = false;
  String? _errorMessage;

  // ── Getters ────────────────────────────────────────────────────────────────

  BookModel? get book => _book;
  bool get isLoading => _isLoading;
  String? get errorMessage => _errorMessage;

  // ── Actions ────────────────────────────────────────────────────────────────

  Future<void> loadBook(String bookId) async {
    _isLoading = true;
    _errorMessage = null;
    notifyListeners();

    try {
      _book = await _dataService.getBookById(bookId);
      if (_book == null) {
        _errorMessage = 'መጽሐፉ አልተገኘም።';
      }
    } catch (e) {
      _errorMessage = 'መጽሐፉን ማምጣት አልተቻለም። እባክዎ እንደገና ይሞክሩ።';
    } finally {
      _isLoading = false;
      notifyListeners();
    }
  }

  Future<void> downloadBook(BuildContext context, String bookId) async {
    _isLoading = true;
    notifyListeners();
    
    await _dataService.downloadBook(bookId);
    
    _isLoading = false;
    notifyListeners();
    
    if (context.mounted) {
      ScaffoldMessenger.of(context).showSnackBar(
        const SnackBar(
          content: Text('Download Complete', style: TextStyle(fontFamily: 'AbyssinicaSIL')),
          backgroundColor: Colors.green,
          duration: Duration(seconds: 2),
        ),
      );
    }
  }

  Future<void> shareBook(BookModel bookModel) async {
    // ignore: deprecated_member_use
    await Share.share('Check out this amazing Amharic book: ${bookModel.title} by ${bookModel.author}!');
  }
}
