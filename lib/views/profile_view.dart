import 'package:flutter/material.dart';
import '../utils/app_colors.dart';
import '../utils/app_constants.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';

class ProfileView extends StatelessWidget {
  const ProfileView({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.background,
      appBar: AppBar(
        title: Text(AppStrings.profile, style: AppTextStyles.appBarTitle),
        backgroundColor: AppColors.background,
        elevation: 0,
        centerTitle: false,
      ),
      body: ListView(
        padding: const EdgeInsets.all(AppDimens.paddingL),
        children: [
          // Profile Header
          Center(
            child: Column(
              children: [
                const CircleAvatar(
                  radius: 50,
                  backgroundColor: AppColors.primaryLight,
                  child: Icon(Icons.person, size: 50, color: AppColors.primary),
                ),
                const SizedBox(height: AppDimens.paddingM),
                Text(
                  'Ana Mohammed Mahmud',
                  style: AppTextStyles.heading2,
                ),
                Text(
                  'ያንብቡ ፍቅረኛ (Avid Reader)',
                  style: AppTextStyles.bodyMedium.copyWith(color: AppColors.textSecondary),
                ),
              ],
            ),
          ),
          const SizedBox(height: AppDimens.paddingXL),
          
          // Stats Section
          Text(
            'የማንበብ መረጃ',
            style: AppTextStyles.heading3,
          ),
          const SizedBox(height: AppDimens.paddingM),
          const Row(
            mainAxisAlignment: MainAxisAlignment.spaceAround,
            children: [
              _StatCard(title: 'ያለቁ', count: '12', icon: Icons.library_books_rounded),
              _StatCard(title: 'የወረዱ', count: '8', icon: Icons.download_done_rounded),
              _StatCard(title: 'ዕልባቶች', count: '45', icon: Icons.bookmark_rounded),
            ],
          ),
          const SizedBox(height: AppDimens.paddingXL),
          
          // Action Buttons
          ListTile(
            leading: const Icon(Icons.settings_rounded, color: AppColors.textSecondary),
            title: Text('ማስተካከያዎች', style: AppTextStyles.bodyLarge),
            trailing: const Icon(Icons.arrow_forward_ios_rounded, size: 16),
            onTap: () {},
          ),
          const Divider(height: 1),
          ListTile(
            leading: const Icon(Icons.help_outline_rounded, color: AppColors.textSecondary),
            title: Text('እርዳታ', style: AppTextStyles.bodyLarge),
            trailing: const Icon(Icons.arrow_forward_ios_rounded, size: 16),
            onTap: () {},
          ),
          const Divider(height: 1),
          ListTile(
            leading: const Icon(Icons.logout_rounded, color: Colors.red),
            title: Text('ውጣ', style: AppTextStyles.bodyLarge.copyWith(color: Colors.red)),
            onTap: () {},
          ),
        ],
      ),
    );
  }
}

class _StatCard extends StatelessWidget {
  final String title;
  final String count;
  final IconData icon;

  const _StatCard({required this.title, required this.count, required this.icon});

  @override
  Widget build(BuildContext context) {
    return Container(
      width: 100,
      padding: const EdgeInsets.symmetric(vertical: AppDimens.paddingL),
      decoration: BoxDecoration(
        color: AppColors.surface,
        borderRadius: BorderRadius.circular(AppDimens.radiusM),
        border: Border.all(color: AppColors.divider),
      ),
      child: Column(
        children: [
          Icon(icon, color: AppColors.primary, size: 28),
          const SizedBox(height: AppDimens.paddingS),
          Text(count, style: AppTextStyles.heading2.copyWith(color: AppColors.primary)),
          Text(title, style: AppTextStyles.caption),
        ],
      ),
    );
  }
}
