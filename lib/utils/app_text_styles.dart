import 'package:flutter/material.dart';
import 'app_colors.dart';

/// All text styles for the app.
///
/// Every style uses [fontFamily] = 'AbyssinicaSIL' so Amharic glyphs
/// render correctly, as required by INSTRUCTIONS.md.
class AppTextStyles {
  AppTextStyles._();

  static const String _font = 'AbyssinicaSIL';

  // ── App bar / headings ──────────────────────────────────────────────────
  static const TextStyle appBarTitle = TextStyle(
    fontFamily: _font,
    fontSize: 20,
    fontWeight: FontWeight.w700,
    color: AppColors.textPrimary,
    letterSpacing: 0.2,
  );

  static const TextStyle heading1 = TextStyle(
    fontFamily: _font,
    fontSize: 28,
    fontWeight: FontWeight.w700,
    color: AppColors.textPrimary,
    height: 1.3,
  );

  static const TextStyle heading2 = TextStyle(
    fontFamily: _font,
    fontSize: 22,
    fontWeight: FontWeight.w700,
    color: AppColors.textPrimary,
    height: 1.35,
  );

  static const TextStyle heading3 = TextStyle(
    fontFamily: _font,
    fontSize: 18,
    fontWeight: FontWeight.w600,
    color: AppColors.textPrimary,
    height: 1.4,
  );

  // ── Body ──────────────────────────────────────────────────────────────────
  static const TextStyle bodyLarge = TextStyle(
    fontFamily: _font,
    fontSize: 16,
    fontWeight: FontWeight.w400,
    color: AppColors.textPrimary,
    height: 1.7,
  );

  static const TextStyle bodyMedium = TextStyle(
    fontFamily: _font,
    fontSize: 14,
    fontWeight: FontWeight.w400,
    color: AppColors.textPrimary,
    height: 1.6,
  );

  static const TextStyle bodySmall = TextStyle(
    fontFamily: _font,
    fontSize: 12,
    fontWeight: FontWeight.w400,
    color: AppColors.textSecondary,
    height: 1.5,
  );

  // ── Labels & captions ─────────────────────────────────────────────────────
  static const TextStyle label = TextStyle(
    fontFamily: _font,
    fontSize: 13,
    fontWeight: FontWeight.w500,
    color: AppColors.textSecondary,
  );

  static const TextStyle caption = TextStyle(
    fontFamily: _font,
    fontSize: 11,
    fontWeight: FontWeight.w400,
    color: AppColors.textHint,
  );

  // ── Author / subtitle ─────────────────────────────────────────────────────
  static const TextStyle author = TextStyle(
    fontFamily: _font,
    fontSize: 14,
    fontWeight: FontWeight.w500,
    color: AppColors.primary,
    height: 1.4,
  );

  // ── Button text ───────────────────────────────────────────────────────────
  static const TextStyle button = TextStyle(
    fontFamily: _font,
    fontSize: 16,
    fontWeight: FontWeight.w700,
    color: Colors.white,
    letterSpacing: 0.3,
  );

  // ── Reader body (adjustable size, set at runtime) ─────────────────────────
  static TextStyle readerBody({
    required double fontSize,
    required Color color,
  }) =>
      TextStyle(
        fontFamily: _font,
        fontSize: fontSize,
        fontWeight: FontWeight.w400,
        color: color,
        height: 1.9,
        letterSpacing: 0.1,
      );

  // ── Category chip label ───────────────────────────────────────────────────
  static const TextStyle chipLabel = TextStyle(
    fontFamily: _font,
    fontSize: 13,
    fontWeight: FontWeight.w600,
  );

  // ── Bottom nav label ──────────────────────────────────────────────────────
  static const TextStyle navLabel = TextStyle(
    fontFamily: _font,
    fontSize: 11,
    fontWeight: FontWeight.w500,
  );
}
