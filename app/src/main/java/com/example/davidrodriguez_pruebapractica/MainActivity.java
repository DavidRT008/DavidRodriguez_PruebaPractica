package com.example.davidrodriguez_pruebapractica;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private BirdAdapter birdAdapter;
    private List<Birds> personajes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        personajes = new ArrayList<>();
        personajes.add(new Birds(R.drawable.red,"Red", "Rojo", "Placaje", "El cardenal rojo es un cardenal del desierto o cardenal norteño redondo y sin extremidades , con plumas rojas que cubren la mayor parte de su cuerpo, de ahí su nombre. Tiene cejas negras y pobladas, un mechón de dos plumas rojas en la cabeza y su cola consta de tres plumas negras cortas con puntas cuadradas. Las plumas de su vientre son de color melocotón y tiene tres pequeñas manchas carmesí dispuestas en una línea horizontal a lo largo de su rostro."));
        personajes.add(new Birds(R.drawable.chuck,"Chuck", "Amarillo", "Acelerar", "Chuck es un pájaro triangular sin extremidades con plumas amarillas. Tiene el pecho blanco, cejas rojas y un pico pequeño pero largo. Su penacho consta de cuatro plumas negras puntiagudas que apuntan hacia atrás, y su cola tiene tres plumas similares que apuntan hacia arriba. En el arte conceptual, Chuck iba a ser redondo como Red. En Angry Birds Toons , el diseño de Chuck fue ligeramente modificado. Ahora su cuerpo se muestra en forma de cono, su cara está colocada un poco más arriba y su cola apunta hacia abajo."));
        personajes.add(new Birds(R.drawable.bomb,"Bomb", "Negro", "Explotar", "Bomb es un pájaro redondo y sin extremidades, cubierto de plumas negras. Tiene cejas rojas y flotantes, y su vientre y párpados son grises. Su rasgo más distintivo es una pluma corta, parecida a una mecha, con la punta amarilla en la cabeza. Es el único miembro de la bandada original que no tiene cola."));
        personajes.add(new Birds(R.drawable.matilda,"Matilda", "Blanco", "Lanzar huevos", "Matilda es un ave sin extremidades, con forma de huevo y cubierta de plumas blancas. Tiene un pico grande y ovalado, dos ojos pequeños y tres pequeñas manchas amarillas en las mejillas que parecen ser maquillaje, y tres plumas negras con puntas cuadradas en la cabeza y en la cola. Este diseño era común hasta 2013, y desde entonces se ha vuelto raro. Una animación del Año del Dragón también la mostró con un diseño similar, con ojos mucho más pequeños y cejas más pobladas."));
        personajes.add(new Birds(R.drawable.hal,"Hal", "Verde", "Boomerang", "Hal es un pájaro verde de tamaño mediano con un enorme pico naranja. Tiene tres plumas negras en la parte superior y cuatro plumas puntiagudas en la cola, un ojo a cada lado de la cara con cejas negras y plumas blancas en la parte inferior. En su diseño animado original de Kombo Studios , tenía tres cejas negras y gruesas, ojos grandes y saltones a un lado de la cabeza (que tienden a cambiar de lugar), un pico amarillo oscuro con la punta naranja y plumas de color verde medio."));
        personajes.add(new Birds(R.drawable.terence,"Terence", "Rojo", "Aplastar", "Terence es un pájaro grande y sin extremidades que se parece mucho a Red . Sus plumas son de color granate y su vientre es beige. Tiene seis manchas más oscuras de distintos tamaños repartidas de forma irregular por su cuerpo, y sus ojeras son del mismo color. También tiene dos arrugas en la cara. En Angry Birds Toons , su cara y cola son más pequeñas, lo que lo hace parecer aún más grande, y las dos arrugas de su frente son más largas. Su plumaje también es de un carmesí más intenso que el original."));
        personajes.add(new Birds(R.drawable.bubbles,"Bubbles", "Naranja", "Inflarse", "Bubbles es un oropéndola redondo y sin extremidades, cubierto principalmente de plumas naranjas, y es el más pequeño de los Angry Birds. Su cresta tiene dos plumas largas y negras con puntas redondeadas de diferente longitud, y su cola tiene dos plumas pequeñas del mismo color con puntas cuadradas. Su pico es pequeño pero largo y se curva hacia arriba. Bubbles tiene plumas de color marrón oscuro en el vientre y alrededor de los ojos, así como dos grandes cejas granates."));


        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        birdAdapter = new BirdAdapter(personajes);
        recyclerView.setAdapter(birdAdapter);
    }
}