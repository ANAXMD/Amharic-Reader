import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../models/book_model.dart';
import '../models/reader_settings_model.dart';
import '../utils/app_colors.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';
import '../viewmodels/reader_viewmodel.dart';
import '../viewmodels/bookmark_viewmodel.dart';
import '../widgets/reader_settings_panel.dart';

/// The main reading interface. Displays the chapter text with
/// adjustable font size and background colour.
class ReaderView extends StatelessWidget {
  final BookModel book;

  const ReaderView({super.key, required this.book});

  @override
  Widget build(BuildContext context) {
    return ChangeNotifierProvider(
      create: (_) => ReaderViewModel(),
      child: _ReaderContent(book: book),
    );
  }
}

class _ReaderContent extends StatelessWidget {
  final BookModel book;
  const _ReaderContent({required this.book});

  Color _bgColor(ReaderBackground bg) => switch (bg) {
        ReaderBackground.sepia => AppColors.readerSepia,
        ReaderBackground.black => AppColors.readerBlack,
        ReaderBackground.white => AppColors.readerWhite,
      };

  Color _textColor(ReaderBackground bg) => switch (bg) {
        ReaderBackground.sepia => AppColors.readerTextOnSepia,
        ReaderBackground.black => AppColors.readerTextOnBlack,
        ReaderBackground.white => AppColors.readerTextOnWhite,
      };

  @override
  Widget build(BuildContext context) {
    final vm = context.watch<ReaderViewModel>();
    final bvm = context.watch<BookmarkViewModel>();

    final bg = _bgColor(vm.settings.background);
    final textColor = _textColor(vm.settings.background);
    final chapter = book.chapters[vm.currentChapterIndex];
    final isBookmarked = bvm.isBookmarked(book.id, vm.currentChapterIndex + 1);

    return AnimatedContainer(
      duration: const Duration(milliseconds: 300),
      color: bg,
      child: Scaffold(
        backgroundColor: Colors.transparent,
        appBar: AppBar(
          backgroundColor: Colors.transparent,
        elevation: 0,
        surfaceTintColor: Colors.transparent,
        leading: GestureDetector(
          onTap: () => Navigator.pop(context),
          child: Icon(Icons.arrow_back_ios_new_rounded, color: textColor, size: 20),
        ),
        title: Column(
          children: [
            Text(book.title,
                style: AppTextStyles.appBarTitle.copyWith(color: textColor, fontSize: 15)),
            Text(book.author,
                style: AppTextStyles.caption.copyWith(color: textColor.withAlpha(160))),
          ],
        ),
        centerTitle: true,
        actions: [
          IconButton(
            icon: Icon(
              isBookmarked ? Icons.bookmark_rounded : Icons.bookmark_border_rounded,
              color: AppColors.primary,
            ),
            onPressed: () {
              bvm.togglePageBookmark(
                bookId: book.id,
                bookTitle: book.title,
                pageNumber: vm.currentChapterIndex + 1,
                chapterNumber: chapter.chapterNumber,
                chapterTitle: chapter.title,
              );
            },
          ),
        ],
      ),
      body: Stack(
        children: [
          // Chapter selector + scrollable text
          Column(
            children: [
              // Chapter selector row
              if (book.chapters.length > 1)
                SizedBox(
                  height: 40,
                  child: ListView.separated(
                    scrollDirection: Axis.horizontal,
                    padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingM),
                    itemCount: book.chapters.length,
                    separatorBuilder: (_, _) => const SizedBox(width: AppDimens.paddingS),
                    itemBuilder: (context, i) {
                      final selected = vm.currentChapterIndex == i;
                      return GestureDetector(
                        onTap: () => context.read<ReaderViewModel>().goToChapter(i),
                        child: AnimatedContainer(
                          duration: const Duration(milliseconds: 200),
                          padding: const EdgeInsets.symmetric(
                              horizontal: AppDimens.paddingM, vertical: AppDimens.paddingXS),
                          decoration: BoxDecoration(
                            color: selected
                                ? AppColors.primary
                                : AppColors.primary.withAlpha(20),
                            borderRadius: BorderRadius.circular(AppDimens.radiusXXL),
                          ),
                          child: Text(
                            '${book.chapters[i].chapterNumber}',
                            style: TextStyle(
                              fontFamily: 'AbyssinicaSIL',
                              fontSize: 13,
                              color: selected ? Colors.white : AppColors.primary,
                              fontWeight: FontWeight.w600,
                            ),
                          ),
                        ),
                      );
                    },
                  ),
                ),

              // Reader body
              Expanded(
                child: SingleChildScrollView(
                  padding: const EdgeInsets.fromLTRB(
                    AppDimens.paddingL,
                    AppDimens.paddingM,
                    AppDimens.paddingL,
                    120,
                  ),
                  child: Text(
                    chapter.content,
                    style: AppTextStyles.readerBody(
                      fontSize: vm.settings.fontSize,
                      color: textColor,
                    ),
                  ),
                ),
              ),
            ],
          ),

          // Progress + settings bar at the bottom
          Positioned(
            left: 0,
            right: 0,
            bottom: 0,
            child: _BottomBar(vm: vm, bg: bg, textColor: textColor, book: book),
          ),

          // Settings overlay
          if (vm.showSettings)
            Positioned(
              left: 0,
              right: 0,
              bottom: 0,
              child: ReaderSettingsPanel(
                settings: vm.settings,
                onFontSizeChanged: (s) => context.read<ReaderViewModel>().setFontSize(s),
                onBackgroundChanged: (b) => context.read<ReaderViewModel>().setBackground(b),
                onClose: () => context.read<ReaderViewModel>().closeSettings(),
              ),
            ),
        ],
      ),
      ),
    );
  }
}

class _BottomBar extends StatelessWidget {
  final ReaderViewModel vm;
  final Color bg;
  final Color textColor;
  final BookModel book;

  const _BottomBar({
    required this.vm,
    required this.bg,
    required this.textColor,
    required this.book,
  });

  @override
  Widget build(BuildContext context) {
    // Progress: fraction of chapters read
    final progress = (vm.currentChapterIndex + 1) / book.chapters.length;

    return Container(
      padding: const EdgeInsets.fromLTRB(
          AppDimens.paddingL, AppDimens.paddingM, AppDimens.paddingL, AppDimens.paddingL),
      decoration: BoxDecoration(
        color: bg,
        border: Border(top: BorderSide(color: textColor.withAlpha(30))),
      ),
      child: Column(
        mainAxisSize: MainAxisSize.min,
        children: [
          Row(
            children: [
              Text('ምዕ. ${vm.currentChapterIndex + 1}',
                  style: TextStyle(
                      fontFamily: 'AbyssinicaSIL',
                      fontSize: 11,
                      color: textColor.withAlpha(160))),
              Expanded(
                child: Padding(
                  padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingM),
                  child: ClipRRect(
                    borderRadius: BorderRadius.circular(2),
                    child: LinearProgressIndicator(
                      value: progress,
                      backgroundColor: textColor.withAlpha(30),
                      valueColor: const AlwaysStoppedAnimation(AppColors.primary),
                      minHeight: 3,
                    ),
                  ),
                ),
              ),
              Text('${(progress * 100).round()}% ተቀርቷል',
                  style: TextStyle(
                      fontFamily: 'AbyssinicaSIL',
                      fontSize: 11,
                      color: textColor.withAlpha(160))),
            ],
          ),
          const SizedBox(height: AppDimens.paddingM),
          Row(
            mainAxisAlignment: MainAxisAlignment.spaceBetween,
            children: [
              // Font size toggle
              Row(
                children: [
                  GestureDetector(
                    onTap: () => context.read<ReaderViewModel>()
                        .setFontSize(vm.settings.fontSize - 2),
                    child: Text('A', style: TextStyle(
                        fontFamily: 'AbyssinicaSIL',
                        fontSize: 14, color: textColor, fontWeight: FontWeight.w700)),
                  ),
                  const SizedBox(width: AppDimens.paddingM),
                  GestureDetector(
                    onTap: () => context.read<ReaderViewModel>()
                        .setFontSize(vm.settings.fontSize + 2),
                    child: Text('A', style: TextStyle(
                        fontFamily: 'AbyssinicaSIL',
                        fontSize: 20, color: textColor, fontWeight: FontWeight.w700)),
                  ),
                ],
              ),

              // Bg colour dots
              Row(
                children: [
                  _BgDot(color: AppColors.readerWhite, isSelected: vm.settings.background == ReaderBackground.white,
                      onTap: () => context.read<ReaderViewModel>().setBackground(ReaderBackground.white)),
                  const SizedBox(width: AppDimens.paddingS),
                  _BgDot(color: AppColors.readerBlack, isSelected: vm.settings.background == ReaderBackground.black,
                      onTap: () => context.read<ReaderViewModel>().setBackground(ReaderBackground.black)),
                ],
              ),

              // Settings gear
              GestureDetector(
                onTap: () => context.read<ReaderViewModel>().toggleSettings(),
                child: Icon(Icons.settings_rounded, color: textColor, size: AppDimens.iconM),
              ),
            ],
          ),
        ],
      ),
    );
  }
}

class _BgDot extends StatelessWidget {
  final Color color;
  final bool isSelected;
  final VoidCallback onTap;

  const _BgDot({required this.color, required this.isSelected, required this.onTap});

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: AnimatedContainer(
        duration: const Duration(milliseconds: 200),
        width: 28,
        height: 28,
        decoration: BoxDecoration(
          color: color,
          shape: BoxShape.circle,
          border: Border.all(
            color: isSelected ? AppColors.primary : AppColors.border,
            width: isSelected ? 2.5 : 1,
          ),
        ),
      ),
    );
  }
}
