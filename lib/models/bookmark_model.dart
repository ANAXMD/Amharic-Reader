/// Represents a user bookmark — either a saved page or a saved quote.
class BookmarkModel {
  final String id;
  final String bookId;
  final String bookTitle;
  final String? quote;
  final int? pageNumber;
  final int? chapterNumber;
  final String? chapterTitle;
  final DateTime savedAt;

  const BookmarkModel({
    required this.id,
    required this.bookId,
    required this.bookTitle,
    this.quote,
    this.pageNumber,
    this.chapterNumber,
    this.chapterTitle,
    required this.savedAt,
  });

  bool get isQuote => quote != null && quote!.isNotEmpty;

  BookmarkModel copyWith({
    String? id,
    String? bookId,
    String? bookTitle,
    String? quote,
    int? pageNumber,
    int? chapterNumber,
    String? chapterTitle,
    DateTime? savedAt,
  }) {
    return BookmarkModel(
      id: id ?? this.id,
      bookId: bookId ?? this.bookId,
      bookTitle: bookTitle ?? this.bookTitle,
      quote: quote ?? this.quote,
      pageNumber: pageNumber ?? this.pageNumber,
      chapterNumber: chapterNumber ?? this.chapterNumber,
      chapterTitle: chapterTitle ?? this.chapterTitle,
      savedAt: savedAt ?? this.savedAt,
    );
  }

  Map<String, dynamic> toJson() => {
        'id': id,
        'bookId': bookId,
        'bookTitle': bookTitle,
        'quote': quote,
        'pageNumber': pageNumber,
        'chapterNumber': chapterNumber,
        'chapterTitle': chapterTitle,
        'savedAt': savedAt.toIso8601String(),
      };

  factory BookmarkModel.fromJson(Map<String, dynamic> json) => BookmarkModel(
        id: json['id'] as String,
        bookId: json['bookId'] as String,
        bookTitle: json['bookTitle'] as String,
        quote: json['quote'] as String?,
        pageNumber: json['pageNumber'] as int?,
        chapterNumber: json['chapterNumber'] as int?,
        chapterTitle: json['chapterTitle'] as String?,
        savedAt: DateTime.parse(json['savedAt'] as String),
      );

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is BookmarkModel &&
          runtimeType == other.runtimeType &&
          id == other.id;

  @override
  int get hashCode => id.hashCode;

  @override
  String toString() =>
      'BookmarkModel(id: $id, bookId: $bookId, pageNumber: $pageNumber)';
}
