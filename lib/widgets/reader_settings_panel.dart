import 'package:flutter/material.dart';
import '../models/reader_settings_model.dart';
import '../utils/app_colors.dart';
import '../utils/app_dimens.dart';
import '../utils/app_text_styles.dart';
import '../utils/app_constants.dart';

/// Bottom sheet panel for reader settings — font size and background colour.
class ReaderSettingsPanel extends StatelessWidget {
  final ReaderSettings settings;
  final ValueChanged<double> onFontSizeChanged;
  final ValueChanged<ReaderBackground> onBackgroundChanged;
  final VoidCallback onClose;

  const ReaderSettingsPanel({
    super.key,
    required this.settings,
    required this.onFontSizeChanged,
    required this.onBackgroundChanged,
    required this.onClose,
  });

  @override
  Widget build(BuildContext context) {
    return Container(
      padding: const EdgeInsets.fromLTRB(
        AppDimens.paddingL,
        AppDimens.paddingM,
        AppDimens.paddingL,
        AppDimens.paddingL,
      ),
      decoration: const BoxDecoration(
        color: AppColors.surface,
        borderRadius: BorderRadius.vertical(top: Radius.circular(AppDimens.radiusXL)),
      ),
      child: Column(
        mainAxisSize: MainAxisSize.min,
        children: [
          // drag handle
          Container(
            width: 40,
            height: 4,
            decoration: BoxDecoration(
              color: AppColors.border,
              borderRadius: BorderRadius.circular(2),
            ),
          ),
          const SizedBox(height: AppDimens.paddingM),
          Text(AppStrings.settingsTitle, style: AppTextStyles.heading3),
          const SizedBox(height: AppDimens.paddingL),

          // Font size row
          Row(
            children: [
              Text('A', style: AppTextStyles.bodySmall.copyWith(fontSize: 12)),
              Expanded(
                child: Slider(
                  value: settings.fontSize,
                  min: 12,
                  max: 32,
                  divisions: 10,
                  activeColor: AppColors.primary,
                  inactiveColor: AppColors.primaryLight,
                  onChanged: onFontSizeChanged,
                ),
              ),
              Text('A', style: AppTextStyles.bodySmall.copyWith(fontSize: 20)),
            ],
          ),
          const SizedBox(height: AppDimens.paddingM),

          // Background colour selector
          Text(AppStrings.backgroundColor, style: AppTextStyles.label),
          const SizedBox(height: AppDimens.paddingS),
          Row(
            mainAxisAlignment: MainAxisAlignment.spaceEvenly,
            children: [
              _BgButton(
                label: AppStrings.colorWhite,
                bg: AppColors.readerWhite,
                isSelected: settings.background == ReaderBackground.white,
                onTap: () => onBackgroundChanged(ReaderBackground.white),
                textColor: AppColors.readerTextOnWhite,
              ),
              _BgButton(
                label: AppStrings.colorSepia,
                bg: AppColors.readerSepia,
                isSelected: settings.background == ReaderBackground.sepia,
                onTap: () => onBackgroundChanged(ReaderBackground.sepia),
                textColor: AppColors.readerTextOnSepia,
              ),
              _BgButton(
                label: AppStrings.colorBlack,
                bg: AppColors.readerBlack,
                isSelected: settings.background == ReaderBackground.black,
                onTap: () => onBackgroundChanged(ReaderBackground.black),
                textColor: AppColors.readerTextOnBlack,
              ),
            ],
          ),
          const SizedBox(height: AppDimens.paddingM),
        ],
      ),
    );
  }
}

class _BgButton extends StatelessWidget {
  final String label;
  final Color bg;
  final Color textColor;
  final bool isSelected;
  final VoidCallback onTap;

  const _BgButton({
    required this.label,
    required this.bg,
    required this.textColor,
    required this.isSelected,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return GestureDetector(
      onTap: onTap,
      child: AnimatedContainer(
        duration: const Duration(milliseconds: 200),
        width: 80,
        height: 48,
        decoration: BoxDecoration(
          color: bg,
          borderRadius: BorderRadius.circular(AppDimens.radiusM),
          border: Border.all(
            color: isSelected ? AppColors.primary : AppColors.border,
            width: isSelected ? 2.5 : 1,
          ),
        ),
        alignment: Alignment.center,
        child: Text(label, style: TextStyle(color: textColor, fontSize: 13, fontFamily: 'AbyssinicaSIL', fontWeight: FontWeight.w600)),
      ),
    );
  }
}
