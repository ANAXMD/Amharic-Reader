import 'package:flutter/material.dart';

/// Central colour palette for the Amharic Literature Reader.
///
/// Based on the reference screenshots: warm cream/sepia background,
/// deep crimson primary accent, and dark-ink text.
class AppColors {
  AppColors._();

  // ── Brand ────────────────────────────────────────────────────────────────
  static const Color primary = Color(0xFFC0152A);       // deep crimson
  static const Color primaryLight = Color(0xFFE8D0D4);  // soft pink tint
  static const Color accent = Color(0xFFB01020);        // darker crimson

  // ── Backgrounds ──────────────────────────────────────────────────────────
  static const Color background = Color(0xFFF5F0EA);    // warm cream
  static const Color surface = Color(0xFFFFFFFF);
  static const Color cardBackground = Color(0xFFFAF7F3);

  // ── Text ─────────────────────────────────────────────────────────────────
  static const Color textPrimary = Color(0xFF1A1A1A);
  static const Color textSecondary = Color(0xFF6B6B6B);
  static const Color textHint = Color(0xFFAAAAAA);

  // ── Reader backgrounds ────────────────────────────────────────────────────
  static const Color readerWhite = Color(0xFFFFFFFF);
  static const Color readerSepia = Color(0xFFFBF0D9);
  static const Color readerBlack = Color(0xFF1A1A1A);

  // ── Reader text colours ────────────────────────────────────────────────────
  static const Color readerTextOnWhite = Color(0xFF1A1A1A);
  static const Color readerTextOnSepia = Color(0xFF3B2A1A);
  static const Color readerTextOnBlack = Color(0xFFE8E0D8);

  // ── Divider / border ──────────────────────────────────────────────────────
  static const Color divider = Color(0xFFE0D8D0);
  static const Color border = Color(0xFFD4CCC4);

  // ── Category chip ────────────────────────────────────────────────────────
  static const Color chipSelected = primary;
  static const Color chipUnselected = Color(0xFFF0EBE5);
}
