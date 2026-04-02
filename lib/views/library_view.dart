import 'package:flutter/material.dart';
import '../models/book_model.dart';
import '../services/mock_data_service.dart';
import '../utils/app_colors.dart';
import '../utils/app_constants.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';
import '../widgets/book_card.dart';
import 'book_detail_view.dart';

class LibraryView extends StatelessWidget {
  const LibraryView({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.background,
      appBar: AppBar(
        title: Text(AppStrings.library, style: AppTextStyles.appBarTitle),
        backgroundColor: AppColors.background,
        elevation: 0,
        centerTitle: false,
      ),
      body: FutureBuilder<List<BookModel>>(
        future: MockDataService.instance.getDownloadedBooks(),
        builder: (context, snapshot) {
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(
              child: CircularProgressIndicator(color: AppColors.primary),
            );
          }

          if (snapshot.hasError) {
            return Center(
              child: Text(
                AppStrings.errorLoading,
                style: AppTextStyles.bodyMedium,
              ),
            );
          }

          final books = snapshot.data ?? [];

          if (books.isEmpty) {
            return Center(
              child: Text(
                'ምንም የወረደ መጽሐፍ የለም', // No downloaded books
                style: AppTextStyles.bodyLarge,
              ),
            );
          }

          return GridView.builder(
            padding: const EdgeInsets.all(AppDimens.paddingM),
            gridDelegate: const SliverGridDelegateWithFixedCrossAxisCount(
              crossAxisCount: 2,
              childAspectRatio: 0.65,
              crossAxisSpacing: AppDimens.paddingM,
              mainAxisSpacing: AppDimens.paddingL,
            ),
            itemCount: books.length,
            itemBuilder: (context, index) {
              final book = books[index];
              return BookCard(
                book: book,
                showBadge: true,
                badgeText: 'ወርዷል', // Downloaded
                onTap: () {
                  Navigator.push(
                    context,
                    MaterialPageRoute(
                      builder: (_) => BookDetailView(book: book),
                    ),
                  );
                },
              );
            },
          );
        },
      ),
    );
  }
}
