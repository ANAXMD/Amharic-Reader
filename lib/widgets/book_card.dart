import 'package:flutter/material.dart';
import '../models/book_model.dart';
import '../utils/app_colors.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';

/// A compact card that shows the book cover, title, and author.
///
/// Tapping the card calls [onTap] — typically to navigate to the
/// Book Detail screen.
class BookCard extends StatelessWidget {
  final BookModel book;
  final VoidCallback? onTap;
  final bool showBadge;
  final String? badgeText;

  const BookCard({
    super.key,
    required this.book,
    this.onTap,
    this.showBadge = false,
    this.badgeText,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: SizedBox(
        width: AppDimens.bookCardWidth,
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            _BookCover(book: book, showBadge: showBadge, badgeText: badgeText),
            const SizedBox(height: AppDimens.paddingS),
            Text(
              book.title,
              style: AppTextStyles.bodyMedium.copyWith(
                fontWeight: FontWeight.w700,
                color: AppColors.textPrimary,
              ),
              maxLines: 2,
              overflow: TextOverflow.ellipsis,
            ),
            const SizedBox(height: 2),
            Text(
              book.author,
              style: AppTextStyles.bodySmall,
              maxLines: 1,
              overflow: TextOverflow.ellipsis,
            ),
          ],
        ),
      ),
    );
  }
}

class _BookCover extends StatelessWidget {
  final BookModel book;
  final bool showBadge;
  final String? badgeText;

  const _BookCover({
    required this.book,
    required this.showBadge,
    this.badgeText,
  });

  @override
  Widget build(BuildContext context) {
    return Stack(
      children: [
        Hero(
          tag: 'book_cover_${book.id}',
          child: Material(
            color: Colors.transparent,
            child: ClipRRect(
              borderRadius: BorderRadius.circular(AppDimens.radiusM),
              child: book.coverImagePath != null
                  ? Image.asset(
                      book.coverImagePath!,
                      width: AppDimens.bookCardWidth,
                      height: AppDimens.bookCoverHeight,
                      fit: BoxFit.cover,
                    )
                  : _PlaceholderCover(book: book),
            ),
          ),
        ),
        if (showBadge && badgeText != null)
          Positioned(
            top: AppDimens.paddingS,
            left: AppDimens.paddingS,
            child: Container(
              padding: const EdgeInsets.symmetric(
                horizontal: AppDimens.paddingS,
                vertical: AppDimens.paddingXS,
              ),
              decoration: BoxDecoration(
                color: AppColors.primary,
                borderRadius: BorderRadius.circular(AppDimens.radiusS),
              ),
              child: Text(
                badgeText!,
                style: AppTextStyles.caption.copyWith(
                  color: Colors.white,
                  fontWeight: FontWeight.w700,
                ),
              ),
            ),
          ),
      ],
    );
  }
}

class _PlaceholderCover extends StatelessWidget {
  final BookModel book;

  const _PlaceholderCover({required this.book});

  /// Derives a colour from the book id so each placeholder is distinct.
  Color _coverColor() {
    const colors = [
      Color(0xFF4A7C59),  // forest green
      Color(0xFF8B6914),  // warm ochre
      Color(0xFF3D6B9E),  // slate blue
      Color(0xFF7B4EA0),  // plum
      Color(0xFF9E4A3D),  // terracotta
    ];
    final index = book.id.hashCode.abs() % colors.length;
    return colors[index];
  }

  @override
  Widget build(BuildContext context) {
    return Container(
      width: AppDimens.bookCardWidth,
      height: AppDimens.bookCoverHeight,
      decoration: BoxDecoration(
        color: _coverColor(),
        borderRadius: BorderRadius.circular(AppDimens.radiusM),
      ),
      child: Padding(
        padding: const EdgeInsets.all(AppDimens.paddingM),
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text(
              book.title,
              style: AppTextStyles.bodySmall.copyWith(
                color: Colors.white.withAlpha(220),
                fontWeight: FontWeight.w700,
                fontSize: 11,
              ),
              textAlign: TextAlign.center,
              maxLines: 4,
              overflow: TextOverflow.ellipsis,
            ),
            const SizedBox(height: AppDimens.paddingS),
            Text(
              book.author,
              style: AppTextStyles.caption.copyWith(
                color: Colors.white.withAlpha(180),
              ),
              textAlign: TextAlign.center,
              maxLines: 2,
              overflow: TextOverflow.ellipsis,
            ),
          ],
        ),
      ),
    );
  }
}
