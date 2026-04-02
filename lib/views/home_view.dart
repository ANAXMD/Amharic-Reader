import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

import '../models/book_model.dart';
import '../utils/app_colors.dart';
import '../utils/app_constants.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';
import '../viewmodels/home_viewmodel.dart';
import '../widgets/book_card.dart';
import 'book_detail_view.dart';

/// The main Home screen showing the library, category filters, and
/// a featured book banner.
class HomeView extends StatelessWidget {
  const HomeView({super.key});

  @override
  Widget build(BuildContext context) {
    return ChangeNotifierProvider(
      create: (_) => HomeViewModel(),
      child: const _HomeContent(),
    );
  }
}

class _HomeContent extends StatelessWidget {
  const _HomeContent();

  @override
  Widget build(BuildContext context) {
    final vm = context.watch<HomeViewModel>();

    return Scaffold(
      backgroundColor: AppColors.background,
      appBar: AppBar(
        backgroundColor: AppColors.background,
        elevation: 0,
        surfaceTintColor: Colors.transparent,
        leading: IconButton(
          icon: const Icon(Icons.menu_rounded, color: AppColors.textPrimary),
          onPressed: () {},
        ),
        title: Text(AppStrings.appName, style: AppTextStyles.appBarTitle),
        centerTitle: true,
        actions: [
          IconButton(
            icon: const Icon(Icons.search_rounded, color: AppColors.textPrimary),
            onPressed: () {},
          ),
        ],
      ),
      body: vm.isLoading
          ? const Center(child: CircularProgressIndicator(color: AppColors.primary))
          : vm.errorMessage != null
              ? _ErrorState(message: vm.errorMessage!, onRetry: vm.loadBooks)
              : _BookLibrary(vm: vm),
    );
  }
}

// ── Error state ────────────────────────────────────────────────────────────────
class _ErrorState extends StatelessWidget {
  final String message;
  final VoidCallback onRetry;

  const _ErrorState({required this.message, required this.onRetry});

  @override
  Widget build(BuildContext context) {
    return Center(
      child: Column(
        mainAxisAlignment: MainAxisAlignment.center,
        children: [
          const Icon(Icons.error_outline_rounded, color: AppColors.primary, size: 48),
          const SizedBox(height: AppDimens.paddingM),
          Text(message, style: AppTextStyles.bodyMedium, textAlign: TextAlign.center),
          const SizedBox(height: AppDimens.paddingL),
          ElevatedButton(
            style: ElevatedButton.styleFrom(backgroundColor: AppColors.primary),
            onPressed: onRetry,
            child: Text(AppStrings.retry, style: AppTextStyles.button),
          ),
        ],
      ),
    );
  }
}

// ── Main library body ──────────────────────────────────────────────────────────
class _BookLibrary extends StatelessWidget {
  final HomeViewModel vm;
  const _BookLibrary({required this.vm});

  @override
  Widget build(BuildContext context) {
    return CustomScrollView(
      slivers: [
        // Featured book banner
        SliverToBoxAdapter(child: _FeaturedBanner(book: vm.allBooks.first)),

        // Category chips
        SliverToBoxAdapter(child: _CategoryChips(vm: vm)),

        // Section header
        SliverToBoxAdapter(
          child: Padding(
            padding: const EdgeInsets.fromLTRB(
                AppDimens.paddingM, AppDimens.paddingL, AppDimens.paddingM, AppDimens.paddingS),
            child: Row(
              mainAxisAlignment: MainAxisAlignment.spaceBetween,
              children: [
                Text(AppStrings.newArrivals, style: AppTextStyles.heading3),
                Text(AppStrings.viewAll,
                    style: AppTextStyles.label.copyWith(color: AppColors.primary)),
              ],
            ),
          ),
        ),

        // Book grid
        SliverPadding(
          padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingM),
          sliver: SliverGrid(
            delegate: SliverChildBuilderDelegate(
              (context, index) {
                final book = vm.filteredBooks[index];
                return BookCard(
                  book: book,
                  showBadge: index == 0,
                  badgeText: 'አዲስ',
                  onTap: () => _openDetail(context, book),
                );
              },
              childCount: vm.filteredBooks.length,
            ),
            gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
              crossAxisCount: 2,
              mainAxisSpacing: AppDimens.paddingL,
              crossAxisSpacing: AppDimens.paddingM,
              childAspectRatio: 0.62,
            ),
          ),
        ),
        const SliverToBoxAdapter(child: SizedBox(height: AppDimens.paddingXL)),
      ],
    );
  }

  void _openDetail(BuildContext context, BookModel book) {
    Navigator.push(
      context,
      MaterialPageRoute(builder: (_) => BookDetailView(book: book)),
    );
  }
}

// ── Featured book banner ───────────────────────────────────────────────────────
class _FeaturedBanner extends StatelessWidget {
  final BookModel book;
  const _FeaturedBanner({required this.book});

  @override
  Widget build(BuildContext context) {
    return Container(
      margin: const EdgeInsets.all(AppDimens.paddingM),
      padding: const EdgeInsets.all(AppDimens.paddingL),
      decoration: BoxDecoration(
        color: AppColors.primaryLight,
        borderRadius: BorderRadius.circular(AppDimens.radiusL),
      ),
      child: Row(
        children: [
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Container(
                  padding: const EdgeInsets.symmetric(
                      horizontal: AppDimens.paddingS, vertical: AppDimens.paddingXS),
                  decoration: BoxDecoration(
                    color: AppColors.primary.withAlpha(20),
                    borderRadius: BorderRadius.circular(AppDimens.radiusS),
                  ),
                  child: Text(AppStrings.featuredBook,
                      style: AppTextStyles.caption.copyWith(color: AppColors.primary)),
                ),
                const SizedBox(height: AppDimens.paddingS),
                Text(book.title,
                    style: AppTextStyles.heading2.copyWith(color: AppColors.textPrimary),
                    maxLines: 2),
                const SizedBox(height: AppDimens.paddingXS),
                Text(book.author, style: AppTextStyles.author, maxLines: 1),
                const SizedBox(height: AppDimens.paddingM),
                SizedBox(
                  height: 40,
                  child: ElevatedButton(
                    style: ElevatedButton.styleFrom(
                      backgroundColor: AppColors.primary,
                      shape: RoundedRectangleBorder(
                        borderRadius: BorderRadius.circular(AppDimens.radiusXXL),
                      ),
                    ),
                    onPressed: () => Navigator.push(
                      context,
                      MaterialPageRoute(builder: (_) => BookDetailView(book: book)),
                    ),
                    child: Text(AppStrings.readNow, style: AppTextStyles.button),
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(width: AppDimens.paddingM),
          const Icon(Icons.menu_book_rounded, size: 80, color: AppColors.textHint),
        ],
      ),
    );
  }
}

// ── Category chips ─────────────────────────────────────────────────────────────
class _CategoryChips extends StatelessWidget {
  final HomeViewModel vm;
  const _CategoryChips({required this.vm});

  @override
  Widget build(BuildContext context) {
    return SizedBox(
      height: 44,
      child: ListView.separated(
        scrollDirection: Axis.horizontal,
        padding: const EdgeInsets.symmetric(horizontal: AppDimens.paddingM),
        itemCount: vm.categories.length,
        separatorBuilder: (_, _) => const SizedBox(width: AppDimens.paddingS),
        itemBuilder: (context, i) {
          final cat = vm.categories[i];
          final selected = vm.selectedCategory == cat;
          return GestureDetector(
            onTap: () => context.read<HomeViewModel>().selectCategory(cat),
            child: AnimatedContainer(
              duration: const Duration(milliseconds: 200),
              padding: const EdgeInsets.symmetric(
                  horizontal: AppDimens.paddingM, vertical: AppDimens.paddingS),
              decoration: BoxDecoration(
                color: selected ? AppColors.primary : AppColors.chipUnselected,
                borderRadius: BorderRadius.circular(AppDimens.radiusXXL),
              ),
              child: Text(
                cat,
                style: AppTextStyles.chipLabel.copyWith(
                  color: selected ? Colors.white : AppColors.textSecondary,
                ),
              ),
            ),
          );
        },
      ),
    );
  }
}
