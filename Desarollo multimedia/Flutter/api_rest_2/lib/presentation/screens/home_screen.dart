import 'package:api_rest_2/provider/rickmorty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {

  final controller = ScrollController();
  bool isLoading = false;
  int pagina = 1;

  @override
  void initState() {
    super.initState();
    
    final rickmortyProvider = RickmortyProvider();
    rickmortyProvider.obtenerPersonajes(pagina);

    controller.addListener(() async {
      if (controller.position.pixels == controller.position.maxScrollExtent){
        setState(() {
          isLoading = true;
        });
          pagina++;
          await rickmortyProvider.obtenerPersonajes(pagina);
          setState(() {
            isLoading = false;
          });
      }
    },);
  }

  @override
  Widget build(BuildContext context) {
    // Iportante hacerlo aquí
    final rickAndMortyProvider = RickmortyProvider();

    return Scaffold(
      appBar: AppBar(title: Text("Rick & Morty"), centerTitle: true),
      body: SizedBox(
        height: double.infinity,
        width: double.infinity,
        child: rickAndMortyProvider.personajes.isEmpty 
        ? ListaPersonajes(controller: controller,isLoading: isLoading,rickmortyProvider: rickAndMortyProvider,)
        : Center(child: CircularProgressIndicator.adaptive(),)
      ),
    );
  }
}

class ListaPersonajes extends StatelessWidget {

  final RickmortyProvider rickmortyProvider;
  final ScrollController controller;
  final bool isLoading;

  const new({super.key, required this.rickmortyProvider, required this.controller, required this.isLoading});

  @override
  Widget build(BuildContext context) {
    return GridView.builder(
      gridDelegate: SliverGridDelegateWithFixedCrossAxisCount(
        crossAxisCount: 2,
      ),
      itemCount: isLoading 
      ? rickmortyProvider.personajes.length+2
      : rickmortyProvider.personajes.length,
      itemBuilder: (context, index) {
        if (index<rickmortyProvider.personajes.length){
          final personaje = rickmortyProvider.personajes[index];
          return GestureDetector(
            onTap: () {
              context.go("detalle", extra: personaje);
            },
            child: Card(
              child: Column(
                children: [
                  Expanded(child: Image.network(personaje.image)),
                  Text(
                    personaje.name,
                    style: TextStyle(fontSize: 16, overflow: .ellipsis),
                  ),
                ],
              ),
            ),
          );
        } else {
          return Center(child: CircularProgressIndicator.adaptive(),);
        }
      },
    );
  }
}
