import 'package:api_rest_2/models/Personaje.dart';
import 'package:flutter/material.dart';

class DetailScreen extends StatelessWidget {
  
  final Personaje personaje;

  const DetailScreen({super.key, required this.personaje});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
         child: Text('Detalle de ${personaje.name}'),
      ),
    );
  }
}