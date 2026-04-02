import 'package:flutter/foundation.dart';
import '../models/reader_settings_model.dart';

/// ViewModel for the Reader screen.
///
/// Manages the current chapter index and user reading preferences
/// (font size, background colour).
class ReaderViewModel extends ChangeNotifier {
  // ── State ──────────────────────────────────────────────────────────────────

  ReaderSettings _settings = const ReaderSettings();
  int _currentChapterIndex = 0;
  bool _showSettings = false;

  // ── Getters ────────────────────────────────────────────────────────────────

  ReaderSettings get settings => _settings;
  int get currentChapterIndex => _currentChapterIndex;
  bool get showSettings => _showSettings;

  // ── Actions ────────────────────────────────────────────────────────────────

  void setFontSize(double size) {
    _settings = _settings.copyWith(fontSize: size.clamp(12.0, 32.0));
    notifyListeners();
  }

  void setBackground(ReaderBackground background) {
    _settings = _settings.copyWith(background: background);
    notifyListeners();
  }

  void goToChapter(int index) {
    _currentChapterIndex = index;
    notifyListeners();
  }

  void toggleSettings() {
    _showSettings = !_showSettings;
    notifyListeners();
  }

  void closeSettings() {
    _showSettings = false;
    notifyListeners();
  }
}
