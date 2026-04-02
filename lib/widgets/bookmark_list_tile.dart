import 'package:flutter/material.dart';
import '../models/bookmark_model.dart';
import '../utils/app_colors.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';

/// A list tile representing a single bookmark (page or quote).
class BookmarkListTile extends StatelessWidget {
  final BookmarkModel bookmark;
  final VoidCallback? onTap;
  final VoidCallback? onDelete;

  const BookmarkListTile({
    super.key,
    required this.bookmark,
    this.onTap,
    this.onDelete,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: Container(
        margin: const EdgeInsets.only(bottom: AppDimens.paddingM),
        decoration: BoxDecoration(
          color: AppColors.cardBackground,
          borderRadius: BorderRadius.circular(AppDimens.radiusL),
          border: Border.all(color: AppColors.divider),
        ),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // Header row
            Padding(
              padding: const EdgeInsets.fromLTRB(
                AppDimens.paddingM,
                AppDimens.paddingM,
                AppDimens.paddingS,
                AppDimens.paddingS,
              ),
              child: Row(
                children: [
                  Container(
                    width: 8,
                    height: 8,
                    decoration: const BoxDecoration(
                      color: AppColors.primary,
                      shape: BoxShape.circle,
                    ),
                  ),
                  const SizedBox(width: AppDimens.paddingS),
                  Expanded(
                    child: Text(
                      '${bookmark.bookTitle} • $_location',
                      style: AppTextStyles.label.copyWith(
                        color: AppColors.primary,
                        fontWeight: FontWeight.w700,
                      ),
                    ),
                  ),
                  if (onDelete != null)
                    GestureDetector(
                      onTap: onDelete,
                      child: const Icon(
                        Icons.more_horiz,
                        color: AppColors.textHint,
                        size: 20,
                      ),
                    ),
                ],
              ),
            ),

            // Content
            if (bookmark.isQuote)
              Container(
                margin: const EdgeInsets.fromLTRB(
                  AppDimens.paddingM,
                  0,
                  AppDimens.paddingM,
                  AppDimens.paddingM,
                ),
                padding: const EdgeInsets.all(AppDimens.paddingM),
                decoration: BoxDecoration(
                  color: AppColors.primaryLight.withAlpha(60),
                  borderRadius: BorderRadius.circular(AppDimens.radiusS),
                  border: Border(
                    left: BorderSide(color: AppColors.primary, width: 3),
                  ),
                ),
                child: Text(
                  '"${bookmark.quote!}"',
                  style: AppTextStyles.bodyMedium.copyWith(
                    fontStyle: FontStyle.italic,
                  ),
                ),
              ),

            Padding(
              padding: const EdgeInsets.fromLTRB(
                AppDimens.paddingM,
                0,
                AppDimens.paddingM,
                AppDimens.paddingM,
              ),
              child: Text(
                _savedDate,
                style: AppTextStyles.caption,
                textAlign: TextAlign.right,
              ),
            ),
          ],
        ),
      ),
    );
  }

  String get _location {
    if (bookmark.chapterTitle != null) return bookmark.chapterTitle!;
    if (bookmark.pageNumber != null) return 'ገጽ ${bookmark.pageNumber}';
    return '';
  }

  String get _savedDate {
    final d = bookmark.savedAt;
    return '${d.year}/${d.month.toString().padLeft(2, '0')}/${d.day.toString().padLeft(2, '0')}';
  }
}
