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

  bool isLoading = false;

  @override
  void initState() {
    super.initState();

    isLoading = true;
    setState(() {
      
    });
    RickmortyProvider().obtenerPersonajes();
    isLoading = false;
    setState(() {
      
    });
  }

  @override
  Widget build(BuildContext context) {

    // Iportante hacerlo aquí
    final rickAndMortyProvider = RickmortyProvider();

    return Scaffold(
      appBar: AppBar(title: Text("Rick & Morty"),centerTitle: true,),
      body: FutureBuilder(
        future: rickAndMortyProvider.obtenerPersonajes(), 
        builder: (context, snapshot) {
          if (snapshot.hasError){
            return Center(child: Text("Se a producido un error"));
          }else if (snapshot.connectionState == ConnectionState.waiting){
            return Center(child: CircularProgressIndicator.adaptive());
          }else{

            final _personajes = rickAndMortyProvider.personajes;

            return  Center(child: GridView.builder(

              gridDelegate: SliverGridDelegateWithFixedCrossAxisCount(crossAxisCount: 2, ), 
              itemCount: _personajes.length,
              itemBuilder: (context, index) {
                final personaje = _personajes[index];
                return GestureDetector(
                  onTap: () {
                    context.go("detalle", extra: personaje);
                  },
                  child: Card(
                    child: Column(
                      children: [
                        Expanded(child: Image.network(personaje.image)),
                        Text(personaje.name, style: TextStyle(fontSize: 16, overflow: .ellipsis),)
                      ],
                    )
                  ),
                );
              },
              ));
          }
        })

    );
  }
}