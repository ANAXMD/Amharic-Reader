/// Represents a single chapter within a book.
class Chapter {
  final String id;
  final String title;
  final String content;
  final int chapterNumber;

  const Chapter({
    required this.id,
    required this.title,
    required this.content,
    required this.chapterNumber,
  });

  Chapter copyWith({
    String? id,
    String? title,
    String? content,
    int? chapterNumber,
  }) {
    return Chapter(
      id: id ?? this.id,
      title: title ?? this.title,
      content: content ?? this.content,
      chapterNumber: chapterNumber ?? this.chapterNumber,
    );
  }

  Map<String, dynamic> toJson() => {
        'id': id,
        'title': title,
        'content': content,
        'chapterNumber': chapterNumber,
      };

  factory Chapter.fromJson(Map<String, dynamic> json) => Chapter(
        id: json['id'] as String,
        title: json['title'] as String,
        content: json['content'] as String,
        chapterNumber: json['chapterNumber'] as int,
      );
}

/// Represents a book in the Amharic Literature Reader.
///
/// Contains all metadata and content needed to display book details
/// and allow the user to read the book.
class BookModel {
  final String id;
  final String title;
  final String author;
  final String summary;
  final List<Chapter> chapters;
  final String? coverImagePath;
  final String? category;
  final int? publishYear;
  final int? pageCount;

  const BookModel({
    required this.id,
    required this.title,
    required this.author,
    required this.summary,
    required this.chapters,
    this.coverImagePath,
    this.category,
    this.publishYear,
    this.pageCount,
  });

  BookModel copyWith({
    String? id,
    String? title,
    String? author,
    String? summary,
    List<Chapter>? chapters,
    String? coverImagePath,
    String? category,
    int? publishYear,
    int? pageCount,
  }) {
    return BookModel(
      id: id ?? this.id,
      title: title ?? this.title,
      author: author ?? this.author,
      summary: summary ?? this.summary,
      chapters: chapters ?? this.chapters,
      coverImagePath: coverImagePath ?? this.coverImagePath,
      category: category ?? this.category,
      publishYear: publishYear ?? this.publishYear,
      pageCount: pageCount ?? this.pageCount,
    );
  }

  Map<String, dynamic> toJson() => {
        'id': id,
        'title': title,
        'author': author,
        'summary': summary,
        'chapters': chapters.map((c) => c.toJson()).toList(),
        'coverImagePath': coverImagePath,
        'category': category,
        'publishYear': publishYear,
        'pageCount': pageCount,
      };

  factory BookModel.fromJson(Map<String, dynamic> json) => BookModel(
        id: json['id'] as String,
        title: json['title'] as String,
        author: json['author'] as String,
        summary: json['summary'] as String,
        chapters: (json['chapters'] as List<dynamic>)
            .map((e) => Chapter.fromJson(e as Map<String, dynamic>))
            .toList(),
        coverImagePath: json['coverImagePath'] as String?,
        category: json['category'] as String?,
        publishYear: json['publishYear'] as int?,
        pageCount: json['pageCount'] as int?,
      );

  @override
  bool operator ==(Object other) =>
      identical(this, other) ||
      other is BookModel && runtimeType == other.runtimeType && id == other.id;

  @override
  int get hashCode => id.hashCode;

  @override
  String toString() => 'BookModel(id: $id, title: $title, author: $author)';
}
