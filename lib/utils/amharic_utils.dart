/// Utility class for handling Amharic text manipulations.
class AmharicUtils {
  AmharicUtils._();

  /// Normalizes Amharic homophones to a standardized base letter.
  /// 
  /// Amharic has several letters that sound identical but are written differently
  /// (e.g., ሀ, ሐ, ኀ or ሰ, ሠ). This method collapses these families into a single
  /// representation so that text searches are not case/character sensitive.
  static String normalize(String text) {
    if (text.isEmpty) return text;

    // Convert to lowercase to handle any English/Latin text overlap safely
    String normalized = text.toLowerCase();

    // 1. 'Ha' family: Normalize ሐ, ኀ, ኸ to ሀ
    normalized = normalized.replaceAll(RegExp(r'[ሐኀኸ]'), 'ሀ');
    normalized = normalized.replaceAll(RegExp(r'[ሑኁኹ]'), 'ሁ');
    normalized = normalized.replaceAll(RegExp(r'[ሒኂኺ]'), 'ሂ');
    normalized = normalized.replaceAll(RegExp(r'[ሓኃኻ]'), 'ሃ');
    normalized = normalized.replaceAll(RegExp(r'[ሔኄኼ]'), 'ሄ');
    normalized = normalized.replaceAll(RegExp(r'[ሕኅኽ]'), 'ህ');
    normalized = normalized.replaceAll(RegExp(r'[ሖኆኾ]'), 'ሆ');

    // 2. 'Sa' family: Normalize ሠ to ሰ
    normalized = normalized.replaceAll(RegExp(r'[ሠ]'), 'ሰ');
    normalized = normalized.replaceAll(RegExp(r'[ሡ]'), 'ሱ');
    normalized = normalized.replaceAll(RegExp(r'[ሢ]'), 'ሲ');
    normalized = normalized.replaceAll(RegExp(r'[ሣ]'), 'ሳ');
    normalized = normalized.replaceAll(RegExp(r'[ሤ]'), 'ሴ');
    normalized = normalized.replaceAll(RegExp(r'[ሥ]'), 'ስ');
    normalized = normalized.replaceAll(RegExp(r'[ሦ]'), 'ሶ');

    // 3. 'A' family: Normalize ዐ to አ
    normalized = normalized.replaceAll(RegExp(r'[ዐ]'), 'አ');
    normalized = normalized.replaceAll(RegExp(r'[ዑ]'), 'ኡ');
    normalized = normalized.replaceAll(RegExp(r'[ዒ]'), 'ኢ');
    normalized = normalized.replaceAll(RegExp(r'[ዓ]'), 'ኣ');
    normalized = normalized.replaceAll(RegExp(r'[ዔ]'), 'ኤ');
    normalized = normalized.replaceAll(RegExp(r'[ዕ]'), 'እ');
    normalized = normalized.replaceAll(RegExp(r'[ዖ]'), 'ኦ');

    // 4. 'Tse' family: Normalize ፀ to ጸ
    normalized = normalized.replaceAll(RegExp(r'[ፀ]'), 'ጸ');
    normalized = normalized.replaceAll(RegExp(r'[ፁ]'), 'ጹ');
    normalized = normalized.replaceAll(RegExp(r'[ፂ]'), 'ጺ');
    normalized = normalized.replaceAll(RegExp(r'[ፃ]'), 'ጻ');
    normalized = normalized.replaceAll(RegExp(r'[ፄ]'), 'ጼ');
    normalized = normalized.replaceAll(RegExp(r'[ፅ]'), 'ጽ');
    normalized = normalized.replaceAll(RegExp(r'[ፆ]'), 'ጾ');

    return normalized;
  }
}
