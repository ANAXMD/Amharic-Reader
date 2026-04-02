import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../utils/app_colors.dart';
import '../utils/app_constants.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';
import '../viewmodels/bookmark_viewmodel.dart';
import '../widgets/bookmark_list_tile.dart';

/// Displays all of the user's saved bookmarks — both page bookmarks and
/// saved quotes — in a tabbed layout matching the reference screenshots.
class BookmarksView extends StatelessWidget {
  const BookmarksView({super.key});

  @override
  Widget build(BuildContext context) {
    return DefaultTabController(
      length: 2,
      child: Scaffold(
        backgroundColor: AppColors.background,
        appBar: AppBar(
          backgroundColor: AppColors.background,
          elevation: 0,
          surfaceTintColor: Colors.transparent,
          title: Text(AppStrings.bookmarks, style: AppTextStyles.appBarTitle),
          centerTitle: true,
          bottom: TabBar(
            labelColor: AppColors.primary,
            unselectedLabelColor: AppColors.textSecondary,
            indicatorColor: AppColors.primary,
            indicatorWeight: 2.5,
            labelStyle: AppTextStyles.chipLabel,
            tabs: const [
              Tab(text: 'ዕলቤቶች (Bookmarks)'),
              Tab(text: 'ማስታወሻዎች (Annotations)'),
            ],
          ),
        ),
        body: const TabBarView(
          children: [
            _PageBookmarksTab(),
            _QuoteBookmarksTab(),
          ],
        ),
        floatingActionButton: FloatingActionButton(
          backgroundColor: AppColors.primary,
          onPressed: () {},
          child: const Icon(Icons.add_rounded, color: Colors.white),
        ),
      ),
    );
  }
}

// ── Page bookmarks tab ─────────────────────────────────────────────────────────
class _PageBookmarksTab extends StatelessWidget {
  const _PageBookmarksTab();

  @override
  Widget build(BuildContext context) {
    final bvm = context.watch<BookmarkViewModel>();
    final items = bvm.pageBookmarks;

    if (items.isEmpty) {
      return _EmptyState(message: AppStrings.noBookmarks);
    }

    return ListView(
      padding: const EdgeInsets.all(AppDimens.paddingM),
      children: [
        Text(AppStrings.recentBookmarks,
            style: AppTextStyles.label.copyWith(color: AppColors.textSecondary)),
        const SizedBox(height: AppDimens.paddingM),
        ...items.map((bm) => BookmarkListTile(
              bookmark: bm,
              onDelete: () => context.read<BookmarkViewModel>().removeBookmark(bm.id),
            )),
      ],
    );
  }
}

// ── Quote bookmarks tab ────────────────────────────────────────────────────────
class _QuoteBookmarksTab extends StatelessWidget {
  const _QuoteBookmarksTab();

  @override
  Widget build(BuildContext context) {
    final bvm = context.watch<BookmarkViewModel>();
    final items = bvm.quoteBookmarks;

    if (items.isEmpty) {
      return _EmptyState(message: AppStrings.noBookmarks);
    }

    return ListView(
      padding: const EdgeInsets.all(AppDimens.paddingM),
      children: [
        Text(AppStrings.savedQuotes,
            style: AppTextStyles.label.copyWith(color: AppColors.textSecondary)),
        const SizedBox(height: AppDimens.paddingM),
        ...items.map((bm) => BookmarkListTile(
              bookmark: bm,
              onDelete: () => context.read<BookmarkViewModel>().removeBookmark(bm.id),
            )),
      ],
    );
  }
}

// ── Empty state ────────────────────────────────────────────────────────────────
class _EmptyState extends StatelessWidget {
  final String message;
  const _EmptyState({required this.message});

  @override
  Widget build(BuildContext context) {
    return Center(
      child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: [
          const Icon(Icons.bookmark_border_rounded,
              size: 64, color: AppColors.textHint),
          const SizedBox(height: AppDimens.paddingM),
          Text(message,
              style: AppTextStyles.bodyMedium.copyWith(color: AppColors.textHint)),
        ],
      ),
    );
  }
}
