import 'package:flutter_test/flutter_test.dart';
import 'package:amharic_reader/main.dart';

void main() {
  testWidgets('App launches and shows home screen', (WidgetTester tester) async {
    await tester.pumpWidget(const AmharicReaderApp());
    await tester.pump(); // let frames settle

    // The app name appears in the home screen app bar
    expect(find.text('ብርሃን መጻሕፍት'), findsOneWidget);
  });
}
