/// Route name constants used with [Navigator.pushNamed].
class AppRoutes {
  AppRoutes._();

  static const String home = '/';
  static const String bookDetail = '/book-detail';
  static const String reader = '/reader';
  static const String bookmarks = '/bookmarks';
}

/// Hard-coded Amharic UI strings (UTF-8).
/// Spacing / sizing constants live in [AppDimens] (see app_dimens.dart).
class AppStrings {
  AppStrings._();

  static const String appName = 'ብርሃን መጻሕፍት';
  static const String home = 'ቤት';
  static const String library = 'መጻሕፍት';
  static const String bookmarks = 'ዕልባቶች';
  static const String profile = 'መለያ';

  static const String allCategory = 'ሁሉም';
  static const String newArrivals = 'አዲስ የወጡ';
  static const String viewAll = 'ሁሉንም እይ';
  static const String featuredBook = 'የሳምንቱ ምርጥ';

  static const String readNow = 'ያንብቡ';
  static const String download = 'ያውርዱ';
  static const String share = 'ያጋሩ';

  static const String aboutAuthor = 'ስለ ደራሲው';
  static const String summary = 'ማጠቃለያ';
  static const String chapters = 'ምዕራፎች';
  static const String pages = 'ገጾች';
  static const String year = 'ዓ.ም';

  static const String recentBookmarks = 'የቅርብ ጊዜ ዕልባቶች';
  static const String savedQuotes = 'የተሰነዱ ማስታወሻዎች';
  static const String noBookmarks = 'ምንም ዕልባት አልተቀመጠም።';

  static const String settingsTitle = 'አቀማመጦ';
  static const String fontSize = 'ፊደል ቁጥር';
  static const String backgroundColor = 'የዳሰሳ ቀለም';
  static const String colorWhite = 'ነጭ';
  static const String colorSepia = 'ሴፒያ';
  static const String colorBlack = 'ጥቁር';

  static const String loading = 'እየጫነ ነው…';
  static const String retry = 'እንደገና ሞክር';
  static const String errorLoading = 'ማምጣት አልተቻለም።';
}
