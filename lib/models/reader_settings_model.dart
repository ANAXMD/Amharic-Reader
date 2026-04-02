/// Holds user preferences for the reader interface.
class ReaderSettings {
  final double fontSize;
  final ReaderBackground background;

  const ReaderSettings({
    this.fontSize = 18.0,
    this.background = ReaderBackground.white,
  });

  ReaderSettings copyWith({
    double? fontSize,
    ReaderBackground? background,
  }) {
    return ReaderSettings(
      fontSize: fontSize ?? this.fontSize,
      background: background ?? this.background,
    );
  }
}

/// Background color options for the reader interface.
enum ReaderBackground {
  white,
  sepia,
  black,
}
