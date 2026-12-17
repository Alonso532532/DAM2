import 'package:alonso_firebase/firebase_options.dart';
import 'package:alonso_firebase/provider/auth_provider.dart';
import 'package:alonso_firebase/screens/home_screen.dart';
import 'package:alonso_firebase/screens/login_screen.dart';
import 'package:alonso_firebase/screens/register_screen.dart';
import 'package:alonso_firebase/screens/wrapper.dart';
import 'package:firebase_analytics/firebase_analytics.dart';
import 'package:firebase_core/firebase_core.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(
    options: DefaultFirebaseOptions.currentPlatform,
  );

  // Paqute de flutter analytics
  final FirebaseAnalytics analytics = FirebaseAnalytics.instance;

  // hago un evento para analytics registrando la hora, (tarda 24 horas)
  await analytics.logEvent(name: "super_prueba", 
                            parameters: {"timestamp": DateTime.now().toIso8601String()});

  // Paquete Crashlytics fuerzo un error para analizarlo
  // "flutterfire configure" para que se reconfigure y entre en funcionamiento

  //FlutterError.onError = FirebaseCrashlytics.instance.recordFlutterFatalError;
  //FirebaseCrashlytics.instance.crash();

  runApp(const MyApp());

  
}


class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MultiProvider(
      providers: [
        ChangeNotifierProvider(create: (context) => AuthProvider(),)
      ],
      child: MaterialApp(
        title: 'Material App',
        debugShowCheckedModeBanner: false,
        initialRoute: '/',
        routes: {
          '/':(context) => Wrapper(),
          '/login':(context) => LoginScreen(),
          '/home':(context) => HomeScreen(),
          '/register':(context) => RegisterScreen()
        },
      ),
    );
  }
}