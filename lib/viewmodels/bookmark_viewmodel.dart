import 'dart:convert';
import 'package:flutter/foundation.dart';
import 'package:shared_preferences/shared_preferences.dart';
import '../models/bookmark_model.dart';

/// ViewModel for the Bookmarks screen.
///
/// Manages the in-memory list of saved bookmarks and persistently
/// saves them using shared_preferences.
class BookmarkViewModel extends ChangeNotifier {
  static const String _prefsKey = 'amharic_reader_bookmarks';
  List<BookmarkModel> _bookmarks = [];
  bool _isInit = false;

  BookmarkViewModel() {
    _loadBookmarks();
  }

  // ── State ──────────────────────────────────────────────────────────────────

  bool get isInit => _isInit;

  List<BookmarkModel> get bookmarks => List.unmodifiable(_bookmarks);

  List<BookmarkModel> get pageBookmarks =>
      _bookmarks.where((b) => !b.isQuote).toList();

  List<BookmarkModel> get quoteBookmarks =>
      _bookmarks.where((b) => b.isQuote).toList();

  bool isBookmarked(String bookId, int? pageNumber) {
    return _bookmarks.any(
      (b) => b.bookId == bookId && b.pageNumber == pageNumber,
    );
  }

  // ── Persistence ────────────────────────────────────────────────────────────

  Future<void> _loadBookmarks() async {
    try {
      final prefs = await SharedPreferences.getInstance();
      final bookmarksJson = prefs.getStringList(_prefsKey);
      
      if (bookmarksJson != null) {
        _bookmarks = bookmarksJson
            .map((str) => BookmarkModel.fromJson(jsonDecode(str)))
            .toList();
      }
    } catch (e) {
      debugPrint('Failed to load bookmarks: $e');
    } finally {
      _isInit = true;
      notifyListeners();
    }
  }

  Future<void> _saveAndNotify() async {
    notifyListeners();
    try {
      final prefs = await SharedPreferences.getInstance();
      final bookmarksJson = _bookmarks
          .map((b) => jsonEncode(b.toJson()))
          .toList();
      await prefs.setStringList(_prefsKey, bookmarksJson);
    } catch (e) {
      debugPrint('Failed to save bookmarks: $e');
    }
  }

  // ── Actions ────────────────────────────────────────────────────────────────

  void addBookmark(BookmarkModel bookmark) {
    if (!_bookmarks.any((b) => b.id == bookmark.id)) {
      _bookmarks.add(bookmark);
      _saveAndNotify();
    }
  }

  void removeBookmark(String bookmarkId) {
    _bookmarks.removeWhere((b) => b.id == bookmarkId);
    _saveAndNotify();
  }

  void togglePageBookmark({
    required String bookId,
    required String bookTitle,
    required int pageNumber,
    int? chapterNumber,
    String? chapterTitle,
  }) {
    final existing = _bookmarks.where(
      (b) => b.bookId == bookId && b.pageNumber == pageNumber,
    );

    if (existing.isNotEmpty) {
      _bookmarks.removeWhere(
        (b) => b.bookId == bookId && b.pageNumber == pageNumber,
      );
    } else {
      _bookmarks.add(BookmarkModel(
        id: '${bookId}_page_$pageNumber',
        bookId: bookId,
        bookTitle: bookTitle,
        pageNumber: pageNumber,
        chapterNumber: chapterNumber,
        chapterTitle: chapterTitle,
        savedAt: DateTime.now(),
      ));
    }

    _saveAndNotify();
  }

  void addQuoteBookmark({
    required String bookId,
    required String bookTitle,
    required String quote,
    int? chapterNumber,
    String? chapterTitle,
  }) {
    final id = '${bookId}_quote_${DateTime.now().millisecondsSinceEpoch}';
    _bookmarks.add(BookmarkModel(
      id: id,
      bookId: bookId,
      bookTitle: bookTitle,
      quote: quote,
      chapterNumber: chapterNumber,
      chapterTitle: chapterTitle,
      savedAt: DateTime.now(),
    ));
    
    _saveAndNotify();
  }
}
