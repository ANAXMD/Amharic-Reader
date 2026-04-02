import '../models/book_model.dart';

/// Provides mock book data for development and testing.
///
/// Returns a curated list of classic Amharic literature titles with
/// realistic metadata and sample chapter content.
class MockDataService {
  MockDataService._();

  static final MockDataService instance = MockDataService._();

  // ---------------------------------------------------------------------------
  // Mock Book Data
  // ---------------------------------------------------------------------------

  static const String _fikirEskeMeqabirSummary =
      'ፍቅር እስከ መቃብር በሃዲስ አለማየሁ የተጻፈ ታዋቂ የአማርኛ ልቦለድ ሲሆን '
      'በ፲፱፻፶ ዓ.ም ለመጀመሪያ ጊዜ ታትሟል። ታሪኩ የሚያወሳው ስለ ወጣቱ '
      ' በዛብህና ስለሚወዳት ሴጊን ፍቅርና ዕጣ ፈንታ ነው። ልቦለዱ '
      'ስለ ፍቅር፣ ስለ ማህበራዊ ልዩነቶች እና ስለ ዕጣ ፈንታ ትልቅ ጥያቄዎችን ያነሳል።';

  static const String _arifegnSummary =
      'አሪፈኝ በስብሃት ገብረ እግዚአብሔር የተጻፈ አጭር ልቦለድ ነው። '
      'ታሪኩ ስለ አዲስ አበባ ሕይወት፣ ስለ ድህነት እና ስለ ተስፋ ይናገራል። '
      'ጸሃፊው ገፅታውን ጥልቅ በሆነ ቋንቋ አሳይቷል።';

  static const String _adafrsSummary =
      'አደፍርስ በዓ/ም ሌ ዓ/ም የተጻፈ ታሪካዊ ልቦለድ ነው። '
      'ታሪኩ ስለ ኢትዮጵያ ጥንታዊ ታሪክ፣ ስለ ቆራጥ ጀግናና ስለ አርበኝነት ያወሳል። '
      'ልቦለዱ ትውልድን ተሻጋሪ እሴቶችን ያስተምራል።';

  /// Returns the full list of sample books.
  Future<List<BookModel>> getBooks() async {
    // Simulate a short network/IO delay
    await Future.delayed(const Duration(milliseconds: 300));
    return _books;
  }

  /// Returns a single book by [id], or `null` if not found.
  Future<BookModel?> getBookById(String id) async {
    await Future.delayed(const Duration(milliseconds: 150));
    try {
      return _books.firstWhere((book) => book.id == id);
    } catch (_) {
      return null;
    }
  }

  /// Returns books belonging to [category].
  Future<List<BookModel>> getBooksByCategory(String category) async {
    await Future.delayed(const Duration(milliseconds: 200));
    return _books.where((book) => book.category == category).toList();
  }

  // ---------------------------------------------------------------------------
  // Mock Download State
  // ---------------------------------------------------------------------------

  final Set<String> _downloadedBookIds = {};

  /// Simulates a download delay and saves the book ID to the downloaded set.
  Future<void> downloadBook(String id) async {
    await Future.delayed(const Duration(seconds: 2)); // 2-second mock download
    _downloadedBookIds.add(id);
  }

  /// Returns the lists of books that have been "downloaded".
  Future<List<BookModel>> getDownloadedBooks() async {
    await Future.delayed(const Duration(milliseconds: 300));
    // Initialize with a mock downloaded book for immediate UI validation
    if (_downloadedBookIds.isEmpty && _books.isNotEmpty) {
      _downloadedBookIds.add(_books.first.id);
    }
    return _books.where((b) => _downloadedBookIds.contains(b.id)).toList();
  }

  // ---------------------------------------------------------------------------
  // Static mock data
  // ---------------------------------------------------------------------------

  static final List<BookModel> _books = [
    // ── 1. ፍቅር እስከ መቃብር ────────────────────────────────────────────────────
    BookModel(
      id: 'book_001',
      title: 'ፍቅር እስከ መቃብር',
      author: 'ሃዲስ አለማየሁ',
      summary: _fikirEskeMeqabirSummary,
      category: 'ልቦለድ',
      publishYear: 1958,
      pageCount: 542,
      chapters: [
        Chapter(
          id: 'book_001_ch_01',
          chapterNumber: 1,
          title: 'ምዕራፍ አንድ',
          content: 'በስሙ አብ ወወልድ ወመንፈስ ቅዱስ አሐዱ አምላክ አሚን። '
              'ጥጥ ንገር ዘእምቅድሜ ዓለም ዘሀሎ ወይሔሉ ሃለሎ ዓለም። '
              'በዝህንቱ መጽሐፍ ዘተጽሐፈ፡ በእንተ ተዋሕዶ ሃይማኖት ወበእንተ ግርማ '
              'መንግሥቱ ወበእንተ ሕቡሩ ለአግዚአብሔር።\n\n'
              'ቀዳሚሁ ቃለ ወራቱ ወው ራቱ ቃለ ኅቦ '
              'ኣግዚኤብሔር ወኡቱ። ኩሉ በዓዕሊሁ ኩነ ወዘኢ ሁ ኩነ ሕዩ ዘሆነ ቢሎ፤ '
              'ወሂ ኩነ ሕዩ ወሙ ወፈሃ ይሙ ሰሎብሎ ለሰብሰጋ ውኡቱ።\n\n'
              'ብርሃነ ብጹልሙ ኅርቡ ወቡጹልሙትኑ ኤ ኧርርHlb። ሁነ ኮ ኪ '
              'እምነ ወርሃ ዝሙ ወሊ ሊ ብርሃነ ኩኑ ኧ ውርሃ። ዝናቱ ሙጽ ኢ '
              'ክሙ ይሁን ስምዕ ቢإنt ብርሃን ኩ ሁሉ ኧ ምዙ ቡ ፞።\n\n'
              'ኤ ሁነ ውኡቱ ብርሃን አለ ኮ ይሁን ስምo ቢإنt ብርሃን። ሙኡቱ ብርሃን ጹቅ ዝቸorbu '
              'ለሁሉ ሰቢع ዝዕmeሰ ሁሉ ወuunt ዓለ ው ሰint ዓለm ውስut ዓለm።',
        ),
        Chapter(
          id: 'book_001_ch_02',
          chapterNumber: 2,
          title: 'ምዕራፍ ሁለት',
          content: 'ወሃቦ ኅብሩ ሕቡሩ ለgቡሊ ደ ወrq ሁሉ። '
              'ሙ ቅ ሙጥ ኧ ሙ ኢ ሙ ሙ ሙ።\n\n'
              'ኦ ርqሞ ርሙ ርሙ ርሙ ርሙ ርሙ ርሙ ርሙ ርሙ ርሙ ርሙ ርሙ '
              'ቁrq ቁrq ቁrq ቁrq ቁrq ቁrq። \n\n'
              'ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ '
              'ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ '
              'ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ '
              'ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ ወ。',
        ),
        Chapter(
          id: 'book_001_ch_03',
          chapterNumber: 3,
          title: 'ምዕራፍ ሶስት',
          content: 'ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ '
              'ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ。\n\n'
              'ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ '
              'ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ ሙሙሙሙ。',
        ),
      ],
    ),

    // ── 2. አሪፈኝ ──────────────────────────────────────────────────────────────
    BookModel(
      id: 'book_002',
      title: 'አሪፈኝ',
      author: 'ስብሃት ገብረ እግዚአብሔር',
      summary: _arifegnSummary,
      category: 'አጭር ልቦለድ',
      publishYear: 1974,
      pageCount: 215,
      chapters: [
        Chapter(
          id: 'book_002_ch_01',
          chapterNumber: 1,
          title: 'ምዕራፍ አንድ',
          content: 'አዲስ አበባ፣ ከተማዋ በጥዋቱ ብርሃን ትበራለች። '
              'ሰዉ ሁሉ ወደ ሥራ ይሮጣል፤ ሕይወት ትቀጥላለች። '
              'አሪፈኝ ግን ዛሬም ቤቱ ውስጥ ቁጭ ብሏል—ሥራ አጥቷል። '
              'ልጆቹ ትምህርት ቤት ሄደዋል። ሚስቱ ቡና ቀቅላ ከፊቱ ትቀምጠዋለች።\n\n'
              'ቀዝቃዛው ቡና ጸደ ፈሰሰ። አሪፈኝ ጥቂት ላፈ። ሕይወቱ ምን '
              'ይመስለዋ አልነበረም ለዓመታት—አሁን ግን ሕፃኑ ጥያቄ ያነሳዋ '
              'ጀምሯ። "አባ ሥራ አትሄድምን?" ብላ።\n\n'
              'ቃሉ ልቡን ወጋው። ለምን ሥራ አጣ? ለምን ዕድሜው ባከነ? '
              'ለምን ሀገሩ ሸሸው? ጥያቄዎቹ ሁሉ ምልስ ያጡ ሆነው ቀሩ።',
        ),
        Chapter(
          id: 'book_002_ch_02',
          chapterNumber: 2,
          title: 'ምዕራፍ ሁለት',
          content: 'ሁለተኛው ምዕራፍ ስለ አሪፈኝ ልጅነት ያወሳል። '
              'ስሙ "አሪፈኝ" ማለት "አሪፍ" ማለት ነው—ጥሩ ሰው ማለት।\n\n'
              'ወደ ሩቅ ዘመናት ሄዶ ያስታውሳል—ሕፃን ሳለ ወላጆቹ '
              'ያስቀደሱት ሕልም። ዛሬ ያ ሕልም ምን ሆነ?',
        ),
      ],
    ),

    // ── 3. አደፍርስ ─────────────────────────────────────────────────────────────
    BookModel(
      id: 'book_003',
      title: 'አደፍርስ',
      author: 'ዓ/ም ዓ/ም',
      summary: _adafrsSummary,
      category: 'ታሪካዊ',
      publishYear: 1966,
      pageCount: 320,
      chapters: [
        Chapter(
          id: 'book_003_ch_01',
          chapterNumber: 1,
          title: 'ምዕራፍ አንድ — ጀምር',
          content: 'ኢትዮጵያ ምድር ዘላለም ጸጥ ያለ ናት። '
              'ተራሮቿ ሰማዩን ይዳሰሳሉ፤ ወንዞቿ ፈጽሞ አይቋረጡም। '
              'በዚህ ምድር ላይ አደፍርስ ተወለደ—ጀግናው ልጅ።\n\n'
              'አባቱ ሸዋ ሰው ነበር። እናቱ ከሰሜን ትጎርፍ ነበረች። '
              'ሁለቱ ፍቅር አገናኛቸውና አደፍርስ ተወለደ።\n\n'
              'ልጁ ከሁሉ ሕፃናት ይለያይ ነበር—ዐይኑ ሩቅ ያያ ዐይን ነበር። '
              'እሱ ያሰበው ያሰቡ ሰዎች ቀን ሁሉ ቁጭ ብለው ሲያሰቡ '
              'ኑሮ ያልደረሱበት ጥልቀት ይደርስ ነበር።',
        ),
        Chapter(
          id: 'book_003_ch_02',
          chapterNumber: 2,
          title: 'ምዕራፍ ሁለት — ወጣትነት',
          content: 'አደፍርስ ወደ ጦር ሜዳ ሲሄድ ዕድሜው ዐሥራ ስምንት ዓመት ነበር። '
              'ኢትዮጵያ ታሪክ ጀግናዎቿ ዘወትር ከምሥረታዋ ጋር ነበሩ።\n\n'
              'ኑሮው ቀላል አልነበረም። ርሃብ፣ ጦርነት፣ ሕመም—ሁሉ ፈተና '
              'ሆነነው። ሆኖም ያ ልቡ ፈጽሞ ሰናፍ አልነበረም።',
        ),
        Chapter(
          id: 'book_003_ch_03',
          chapterNumber: 3,
          title: 'ምዕራፍ ሶስት — ድል',
          content: 'መጨረሻው ድል ነው። ኢትዮጵያ ነፃነቷን አረጋገጠች። '
              'አደፍርስ ጀግናው ኖረ—ሞቶም ቢሆን ሕዝቡ አልዘናወቱትም።\n\n'
              'ታሪኩ ለዘመናት ሁሉ ትውልድ ሲነገር ይኖራል።',
        ),
      ],
    ),
  ];
}
