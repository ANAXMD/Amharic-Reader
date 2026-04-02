import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../models/book_model.dart';
import '../utils/app_colors.dart';
import '../utils/app_constants.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';
import '../viewmodels/book_detail_viewmodel.dart';
import '../viewmodels/bookmark_viewmodel.dart';
import 'reader_view.dart';

/// Displays detailed information about a [book]: cover, author,
/// summary, stats, and a "Read Now" button.
class BookDetailView extends StatelessWidget {
  final BookModel book;

  const BookDetailView({super.key, required this.book});

  @override
  Widget build(BuildContext context) {
    return ChangeNotifierProvider(
      create: (_) => BookDetailViewModel(),
      child: Scaffold(
        backgroundColor: AppColors.background,
        body: CustomScrollView(
          slivers: [
            _BookSliverAppBar(book: book),
            SliverToBoxAdapter(child: _BookInfo(book: book)),
          ],
        ),
      ),
    );
  }
}

// ── Sliver app bar with book cover ─────────────────────────────────────────────
class _BookSliverAppBar extends StatelessWidget {
  final BookModel book;
  const _BookSliverAppBar({required this.book});

  @override
  Widget build(BuildContext context) {
    return SliverAppBar(
      backgroundColor: AppColors.background,
      elevation: 0,
      surfaceTintColor: Colors.transparent,
      pinned: true,
      expandedHeight: 320,
      leading: GestureDetector(
        onTap: () => Navigator.pop(context),
        child: Container(
          margin: const EdgeInsets.all(AppDimens.paddingS),
          decoration: const BoxDecoration(
            color: AppColors.surface,
            shape: BoxShape.circle,
          ),
          child: const Icon(Icons.arrow_back_ios_new_rounded,
              color: AppColors.textPrimary, size: 18),
        ),
      ),
      actions: [
        Consumer<BookmarkViewModel>(
          builder: (context, bvm, _) {
            final bookmarked = bvm.bookmarks.any((b) => b.bookId == book.id);
            return GestureDetector(
              onTap: () {
                if (bookmarked) {
                  final existing = bvm.bookmarks.firstWhere((b) => b.bookId == book.id);
                  bvm.removeBookmark(existing.id);
                } else {
                  bvm.togglePageBookmark(
                    bookId: book.id,
                    bookTitle: book.title,
                    pageNumber: 1,
                  );
                }
              },
              child: Container(
                margin: const EdgeInsets.all(AppDimens.paddingS),
                decoration: const BoxDecoration(
                  color: AppColors.surface,
                  shape: BoxShape.circle,
                ),
                child: Padding(
                  padding: const EdgeInsets.all(6),
                  child: Icon(
                    bookmarked ? Icons.bookmark_rounded : Icons.bookmark_border_rounded,
                    color: AppColors.primary,
                    size: 22,
                  ),
                ),
              ),
            );
          },
        ),
      ],
      flexibleSpace: FlexibleSpaceBar(
        background: _CoverSection(book: book),
      ),
    );
  }
}

class _CoverSection extends StatelessWidget {
  final BookModel book;
  const _CoverSection({required this.book});

  Color get _coverColor {
    const colors = [
      Color(0xFF4A7C59),
      Color(0xFF8B6914),
      Color(0xFF3D6B9E),
      Color(0xFF7B4EA0),
      Color(0xFF9E4A3D),
    ];
    return colors[book.id.hashCode.abs() % colors.length];
  }

  @override
  Widget build(BuildContext context) {
    return Container(
      color: AppColors.background,
      alignment: Alignment.center,
      padding: const EdgeInsets.only(top: 80),
      child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: [
          // Book cover
          Hero(
            tag: 'book_cover_${book.id}',
            child: Material(
              color: Colors.transparent,
              child: Container(
                width: 160,
                height: 220,
                decoration: BoxDecoration(
                  color: _coverColor,
                  borderRadius: BorderRadius.circular(AppDimens.radiusL),
                  boxShadow: [
                    BoxShadow(
                      color: _coverColor.withAlpha(100),
                      blurRadius: 24,
                      offset: const Offset(0, 12),
                    ),
                  ],
                ),
            child: Padding(
              padding: const EdgeInsets.all(AppDimens.paddingM),
              child: Column(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  Text(
                    book.title,
                    style: const TextStyle(
                      fontFamily: 'AbyssinicaSIL',
                      color: Colors.white,
                      fontSize: 14,
                      fontWeight: FontWeight.w700,
                      height: 1.5,
                    ),
                    textAlign: TextAlign.center,
                    maxLines: 4,
                  ),
                  const SizedBox(height: AppDimens.paddingS),
                  Text(
                    book.author,
                    style: const TextStyle(
                      fontFamily: 'AbyssinicaSIL',
                      color: Colors.white70,
                      fontSize: 11,
                    ),
                    textAlign: TextAlign.center,
                  ),
                ],
              ),
            ),
          ),
            ),
          ),
        ],
      ),
    );
  }
}

// ── Book info section ──────────────────────────────────────────────────────────
class _BookInfo extends StatelessWidget {
  final BookModel book;
  const _BookInfo({required this.book});

  @override
  Widget build(BuildContext context) {
    return Container(
      color: AppColors.background,
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          const SizedBox(height: AppDimens.paddingL),

          // Title + author
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingL),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.center,
              children: [
                Text(book.title,
                    style: AppTextStyles.heading2, textAlign: TextAlign.center),
                const SizedBox(height: AppDimens.paddingXS),
                Text(book.author,
                    style: AppTextStyles.author, textAlign: TextAlign.center),
              ],
            ),
          ),

          const SizedBox(height: AppDimens.paddingL),

          // Read Now button
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingL),
            child: SizedBox(
              width: double.infinity,
              height: 52,
              child: ElevatedButton.icon(
                style: ElevatedButton.styleFrom(
                  backgroundColor: AppColors.primary,
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(AppDimens.radiusXXL),
                  ),
                ),
                icon: const Icon(Icons.menu_book_rounded, color: Colors.white),
                label: Text(AppStrings.readNow, style: AppTextStyles.button),
                onPressed: () {
                  Navigator.push(
                    context,
                    MaterialPageRoute(
                      builder: (_) => ReaderView(book: book),
                    ),
                  );
                },
              ),
            ),
          ),

          const SizedBox(height: AppDimens.paddingM),

          // Download + Share buttons
          Consumer<BookDetailViewModel>(
            builder: (context, vm, _) {
              return Padding(
                padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingL),
                child: Row(
                  children: [
                    Expanded(
                      child: _OutlineBtn(
                        label: AppStrings.download,
                        icon: vm.isLoading
                            ? const SizedBox(
                                width: AppDimens.iconS,
                                height: AppDimens.iconS,
                                child: CircularProgressIndicator(
                                  strokeWidth: 2,
                                  color: AppColors.primary,
                                ),
                              )
                            : const Icon(Icons.download_rounded, size: AppDimens.iconS, color: AppColors.textSecondary),
                        onPressed: vm.isLoading
                            ? null
                            : () => vm.downloadBook(context, book.id),
                      ),
                    ),
                    const SizedBox(width: AppDimens.paddingM),
                    Expanded(
                      child: _OutlineBtn(
                        label: AppStrings.share,
                        icon: const Icon(Icons.share_rounded, size: AppDimens.iconS, color: AppColors.textSecondary),
                        onPressed: () => vm.shareBook(book),
                      ),
                    ),
                  ],
                ),
              );
            },
          ),

          const SizedBox(height: AppDimens.paddingL),

          // Stats row
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingL),
            child: Row(
              mainAxisAlignment: MainAxisAlignment.spaceAround,
              children: [
                _StatChip(
                    icon: Icons.layers_rounded,
                    value: '${book.chapters.length}',
                    label: AppStrings.chapters),
                _StatChip(
                    icon: Icons.menu_book_rounded,
                    value: '${book.pageCount ?? '-'}',
                    label: AppStrings.pages),
                _StatChip(
                    icon: Icons.calendar_today_rounded,
                    value: '${book.publishYear ?? '-'}',
                    label: AppStrings.year),
              ],
            ),
          ),

          const SizedBox(height: AppDimens.paddingL),
          const Divider(color: AppColors.divider, indent: AppDimens.paddingL, endIndent: AppDimens.paddingL),
          const SizedBox(height: AppDimens.paddingM),

          // Summary
          Padding(
            padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingL),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Row(
                  children: [
                    Container(width: 4, height: 20,
                        decoration: BoxDecoration(
                          color: AppColors.primary,
                          borderRadius: BorderRadius.circular(2),
                        )),
                    const SizedBox(width: AppDimens.paddingS),
                    Text(AppStrings.summary, style: AppTextStyles.heading3),
                  ],
                ),
                const SizedBox(height: AppDimens.paddingM),
                Text(book.summary, style: AppTextStyles.bodyLarge),
              ],
            ),
          ),

          const SizedBox(height: AppDimens.paddingXL * 2),
        ],
      ),
    );
  }
}

class _OutlineBtn extends StatelessWidget {
  final String label;
  final Widget icon;
  final VoidCallback? onPressed;

  const _OutlineBtn({
    required this.label, 
    required this.icon, 
    this.onPressed,
  });

  @override
  Widget build(BuildContext context) {
    return OutlinedButton.icon(
      style: OutlinedButton.styleFrom(
        foregroundColor: AppColors.textPrimary,
        side: const BorderSide(color: AppColors.border),
        shape: RoundedRectangleBorder(
          borderRadius: BorderRadius.circular(AppDimens.radiusXXL),
        ),
        padding: const EdgeInsets.symmetric(vertical: AppDimens.paddingM),
      ),
      icon: icon,
      label: Text(label, style: AppTextStyles.label),
      onPressed: onPressed ?? () {},
    );
  }
}

class _StatChip extends StatelessWidget {
  final IconData icon;
  final String value;
  final String label;
  const _StatChip({required this.icon, required this.value, required this.label});

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.symmetric(
          horizontal: AppDimens.paddingM, vertical: AppDimens.paddingM),
      decoration: BoxDecoration(
        color: AppColors.cardBackground,
        borderRadius: BorderRadius.circular(AppDimens.radiusM),
        border: Border.all(color: AppColors.divider),
      ),
      child: Column(
        children: [
          Icon(icon, color: AppColors.primary, size: AppDimens.iconM),
          const SizedBox(height: AppDimens.paddingXS),
          Text(value,
              style: AppTextStyles.heading3.copyWith(color: AppColors.primary)),
          Text(label, style: AppTextStyles.caption),
        ],
      ),
    );
  }
}
