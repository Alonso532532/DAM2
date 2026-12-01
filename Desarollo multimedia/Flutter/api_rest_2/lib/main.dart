import 'package:api_rest_2/models/Personaje.dart';
import 'package:api_rest_2/presentation/screens/screens.dart';
import 'package:api_rest_2/provider/rickmorty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

void main() => runApp(MultiProvider(
  providers: [
    ChangeNotifierProvider(create: (context) => RickmortyProvider(),)
  ],
  child: const MyApp()
  ));

final GoRouter _router = GoRouter(routes: [
  GoRoute(path: '/', builder: (context, state) {
    return HomeScreen();
  },
  routes: [
    GoRoute(path: 'detalle',
    builder: (context, state) {
      final personaje = state.extra as Personaje;
      return DetailScreen(personaje: personaje,);
    },
    ),
    
  ]
  )
]);

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp.router(
      title: 'Material App',
      darkTheme: ThemeData.dark(),
      theme: ThemeData.dark(),
      debugShowCheckedModeBanner: false,
      routerConfig: _router
    );
  }
}