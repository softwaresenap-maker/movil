package co.edu.unab.basicoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.test.espresso.base.Default
import co.edu.unab.basicoapp.ui.theme.BasicoAppTheme
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScrean(){
    Column(
        modifier = Modifier
            .background(Color.Green)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(
            text = "Mi nombre es Fabian Gonzales",
            //fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 8.dp)
                .background(Color.Green)
                .padding(all = 8.dp)
        )

        Text(
            text = "Mi nombre es Fabian Gonzales",
            //fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 8.dp)
                .background(Color.Blue)
                .padding(all = 8.dp)
        )

        Row(
            modifier = Modifier
                .background(Color.Blue)
                .fillMaxWidth(),
            horizontalArrangement =  Arrangement.SpaceAround
        ) {
            Text(text = "inicio", modifier = Modifier.padding(all = 8.dp))
            Text(text = "inicio", modifier = Modifier.padding(all = 8.dp))
            Text(text = "inicio", modifier = Modifier.padding(all = 8.dp))
        }
        Spacer(modifier = Modifier.height(15.dp))
        Image(
            painter = painterResource(id = R.drawable.monalisa),
            contentDescription = "Crisitiano",
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(15.dp))
        TextField(
            value = "",
            onValueChange = {},
            label = { Text(text = "Nombre usuario")}
        )
        Row(){
            Button(onClick = {}) {
                Text("Guardar")
            }
            FilledTonalButton(onClick = {}) {
                Text("Cancelar")

            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun primer_punto(

){
    Column(
        modifier = Modifier
            //.background(Color.Green)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        //Spacer(modifier = Modifier.height(80.dp))
        Image(
            painter = painterResource(id = R.drawable.chuloverde),
            contentDescription = "Chulo verde",
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
            alignment = Alignment.Center
        )
        Text(
            text = "All tasks completed",
            modifier = Modifier
                .padding(top = 24.dp, bottom = 8.dp),

            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Nice work",
            fontSize = 16.sp
        )
        //Spacer(modifier = Modifier.height(50.dp))
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun segundo_punto(

){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 16.dp), // Espacio opcional arriba y abajo para que no pegue al borde
        verticalArrangement = Arrangement.SpaceBetween, // <-- Separa los 3 elementos: arriba, centro y abajo
        horizontalAlignment = Alignment.CenterHorizontally // <-- Centra todo horizontalmente
    ) {

        Text(
            text = "Encabezado",
            modifier = Modifier
                .background(Color(0xFF9EC5FE))
                .padding(10.dp)
        )

        // 2. Fila central con 3 elementos
        Row(
            modifier = Modifier
                .fillMaxWidth() // Este atributo permite que SpaceEvenly distribuya los ítems a lo ancho
                .padding(horizontal = 16.dp)
                .background(Color(0xFFB5D6A7))
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Item 1",
                modifier = Modifier
                    .background(Color(0xFFF3F39E))
                    .padding(10.dp)
            )
            Text(
                text = "Item 2",
                modifier = Modifier
                    .background(Color(0xFFF2C97D))
                    .padding(10.dp)
            )
            Text(
                text = "Item 3",
                modifier = Modifier
                    .background(Color(0xFFC58AF9))
                    .padding(10.dp)
            )
        }

        // 3. Texto inferior
        Text(
            text = "Pie de página",
            modifier = Modifier
                .background(Color(0xFFE6A19E))
                .padding(10.dp)
        )
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun tercer_punto() {
    Column(modifier = Modifier.fillMaxSize()) {
        // Fila Superior (50% del alto)
        Row(modifier = Modifier.weight(1f)) {
            Cuadrante(
                titulo = "Text composable",
                descripcion = "Displays text and follows the recommended Material Design guidelines.",
                colorFondo = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f) // 50% del ancho
            )
            Cuadrante(
                titulo = "Image composable",
                descripcion = "Creates a composable that lays out and draws a given Painter class object.",
                colorFondo = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f) // 50% del ancho
            )
        }

        // Fila Inferior (50% del alto)
        Row(modifier = Modifier.weight(1f)) {
            Cuadrante(
                titulo = "Row composable",
                descripcion = "A layout composable that places its children in a horizontal sequence.",
                colorFondo = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f) // 50% del ancho
            )
            Cuadrante(
                titulo = "Column composable",
                descripcion = "A layout composable that places its children in a vertical sequence.",
                colorFondo = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f) // 50% del ancho
            )
        }
    }
}

@Composable
private fun Cuadrante( //Para evitar repetir lo mismo se crea una función
    titulo: String,
    descripcion: String,
    colorFondo: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = titulo,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = descripcion,
            textAlign = TextAlign.Justify,
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun cuarto_punto() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()) // Permite hacer scroll en pantallas pequeñas
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.modelo),
            contentDescription = "Modelo",
            modifier = Modifier
                .padding(top = 24.dp)
                .size(130.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )


        Text(
            text = "Juan Pérez",
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
        Text(
            text = "Desarrollador Android apasionado por la tecnología y el diseño.",
            fontSize = 15.sp,
            modifier = Modifier.padding(horizontal = 16.dp),
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            EstadisticaItem(numero = "150", etiqueta = "Posts")
            EstadisticaItem(numero = "2.3K", etiqueta = "Seguidores")
            EstadisticaItem(numero = "980", etiqueta = "Likes")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {},
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E4B9E))
            ) {
                Text("Seguir")
            }

            OutlinedButton(
                onClick = {},
                modifier = Modifier.weight(1f),
                border = BorderStroke(1.dp, Color.Gray)
            ) {
                Text(
                    text = "Mensaje",
                    color = Color(0xFF5E4B9E)
                )
            }
        }


        Text(
            text = "Intereses",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ChipInteres("Ciclismo")
            ChipInteres("Programación")
            ChipInteres("UI/UX")
        }

        Spacer(modifier = Modifier.height(8.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ChipInteres("Música")
            ChipInteres("Viajes")
            ChipInteres("Gaming")
        }

        Text(
            text = "Proyectos Recientes",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 12.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
                .background(Color(0xFF8C8C8C)) // Fondo gris de la tarjeta
                .height(IntrinsicSize.Min) // Iguala la altura de la imagen con el contenido
        ) {
            Image(
                painter = painterResource(id = R.drawable.modelo),
                contentDescription = "App de Ciclismo",
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(12.dp)
            ) {
                Text(
                    text = "App de Ciclismo",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = Color.Black
                )
                Text(
                    text = "Aplicación para rastrear rutas de ciclismo con mapas y estadísticas.",
                    fontSize = 13.sp,
                    color = Color.Black,
                    modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                )
                Button(
                    onClick = {},
                    modifier = Modifier.align(Alignment.End),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5E4B9E))
                ) {
                    Text("Ver más", fontSize = 13.sp)
                }
            }
        }
    }
}

// Componentes auxiliares para mantener el código limpio
@Composable
private fun EstadisticaItem(numero: String, etiqueta: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = numero,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Text(
            text = etiqueta,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}

@Composable
private fun ChipInteres(texto: String) {
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(Color(0xFFD6D6D6))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = texto,
            fontSize = 14.sp,
            color = Color.Black
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun quinto_punto() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFECE6F0)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {

            Image(
                painter = painterResource(id = R.drawable.iphone),
                contentDescription = "Modelo",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Fit // Fit evita que se corte el teléfono
            )

            Spacer(modifier = Modifier.height(8.dp))


            Text(
                text = "Nombre del Producto",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )


            Text(
                text = "Categoría del Producto",
                fontSize = 12.sp,
                color = Color.Gray
            )


            Text(
                text = "$99.99",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF5A623), // Color naranja/dorado
                modifier = Modifier.padding(top = 2.dp, bottom = 8.dp)
            )


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Ícono de Editar (integrado en Android):
                IconButton(
                    onClick = { },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_menu_edit),
                        contentDescription = "Editar",
                        tint = Color(0xFF555555)
                    )
                }


                IconButton(
                    onClick = { },
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_menu_delete),
                        contentDescription = "Eliminar",
                        tint = Color(0xFFE53935)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun sexto_punto() {
    // Estados usando '=' y '.value' (sin necesidad de 'by')
    val correo = remember { mutableStateOf("") }
    val contrasena = remember { mutableStateOf("") }
    val colorNaranjaUnab = Color(0xFFE89E28) // Color institucional UNAB

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Logo UNAB (200.dp x 200.dp)
        Image(
            painter = painterResource(id = R.drawable.unab),
            contentDescription = "Logo Universidad UNAB",
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 2. Título "Iniciar Sesión" (28.sp)
        Text(
            text = "Iniciar Sesión",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = colorNaranjaUnab
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 3. Campo Correo Electrónico
        OutlinedTextField(
            value = correo.value,
            onValueChange = { correo.value = it },
            label = { Text("Correo Electrónico") },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_dialog_email),
                    contentDescription = "Correo",
                    tint = Color.Gray
                )
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 4. Campo Contraseña
        OutlinedTextField(
            value = contrasena.value,
            onValueChange = { contrasena.value = it },
            label = { Text("Contraseña") },
            leadingIcon = {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_lock_idle_lock),
                    contentDescription = "Contraseña",
                    tint = Color.Gray
                )
            },
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 5. Botón Iniciar Sesión (alto 50.dp)
        Button(
            onClick = { /* Acción al iniciar sesión */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorNaranjaUnab
            )
        ) {
            Text(
                text = "Iniciar Sesión",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 6. Enlace inferior "¿No tienes una cuenta? Regístrate"
        TextButton(onClick = { /* Acción registro */ }) {
            Text(
                text = "¿No tienes una cuenta? Regístrate",
                color = colorNaranjaUnab,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun septimo_punto() {
    // Contenedor principal de la pantalla con padding general de 16.dp
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // 1. Tarjeta (Card) del producto
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp) // Padding interno de 16.dp marcado arriba y a los lados
            ) {
                // Contenedor Box para superponer el corazón amarillo arriba a la derecha de la imagen
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp) // Altura de 250.dp indicada en la imagen
                ) {
                    // Imagen del computador (cambia R.drawable.pc por el nombre de tu imagen)
                    Image(
                        painter = painterResource(id = R.drawable.pc),
                        contentDescription = "Computador de escritorio",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )

                    // Ícono de corazón amarillo en la esquina superior derecha
                    IconButton(
                        onClick = { /* Acción favorito */ },
                        modifier = Modifier.align(Alignment.TopEnd)
                    ) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.btn_star_big_on),
                            contentDescription = "Favorito",
                            tint = Color(0xFFFFF04B), // Amarillo brillante
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp)) // Separación de 16.dp debajo de la imagen

                // Título del producto (22.sp)
                Text(
                    text = "Nombre del Producto",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E1E1E)
                )

                // Precio en verde brillante (28.sp)
                Text(
                    text = "$99.99",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF64DD17), // Verde brillante de la imagen
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                // Línea divisoria horizontal (Divider)
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    thickness = 1.dp,
                    color = Color.LightGray
                )

                // Descripción del producto (tamaño por defecto - Default)
                Text(
                    text = "Descripción del producto con detalles importantes, características y beneficios.",
                    color = Color(0xFF333333)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp)) // Separación de 8.dp entre la Card y los botones

        // 2. Fila inferior con botones Editar y Eliminar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp) // Separación de 8.dp entre ambos botones
        ) {
            // Botón Editar (morado)
            Button(
                onClick = { /* Acción editar */ },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF5E4B9E)
                )
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_edit),
                    contentDescription = "Editar",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Editar", color = Color.White)
            }

            // Botón Eliminar (rojo)
            Button(
                onClick = { /* Acción eliminar */ },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD93025)
                )
            ) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_delete),
                    contentDescription = "Eliminar",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Eliminar", color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun octavo_punto() {
    // Estados reactivos usando '=' y '.value'
    val nombre = remember { mutableStateOf("") }
    val correo = remember { mutableStateOf("") }
    val contrasena = remember { mutableStateOf("") }
    val confirmarContrasena = remember { mutableStateOf("") }
    val colorNaranjaUnab = Color(0xFFE89E28)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Barra superior con botón de retroceso (flecha izquierda)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { /* Acción volver atrás */ }) {
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_revert),
                    contentDescription = "Volver",
                    tint = Color.Black
                )
            }
        }

        // Contenido principal centrado con márgenes laterales de 32.dp
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // 1. Logo UNAB (150.dp x 150.dp)
            Image(
                painter = painterResource(id = R.drawable.unab),
                contentDescription = "Logo Universidad UNAB",
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 2. Título "Registro de Usuario"
            Text(
                text = "Registro de Usuario",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = colorNaranjaUnab
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Campo Nombre
            OutlinedTextField(
                value = nombre.value,
                onValueChange = { nombre.value = it },
                label = { Text("Nombre") },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_menu_myplaces),
                        contentDescription = "Nombre",
                        tint = Color.Gray
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 4. Campo Correo Electrónico
            OutlinedTextField(
                value = correo.value,
                onValueChange = { correo.value = it },
                label = { Text("Correo Electrónico") },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_dialog_email),
                        contentDescription = "Correo",
                        tint = Color.Gray
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 5. Campo Contraseña
            OutlinedTextField(
                value = contrasena.value,
                onValueChange = { contrasena.value = it },
                label = { Text("Contraseña") },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_lock_idle_lock),
                        contentDescription = "Contraseña",
                        tint = Color.Gray
                    )
                },
                visualTransformation = PasswordVisualTransformation(),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 6. Campo Confirmar Contraseña
            OutlinedTextField(
                value = confirmarContrasena.value,
                onValueChange = { confirmarContrasena.value = it },
                label = { Text("Confirmar Contraseña") },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_lock_idle_lock),
                        contentDescription = "Confirmar Contraseña",
                        tint = Color.Gray
                    )
                },
                visualTransformation = PasswordVisualTransformation(),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 7. Botón Registrarse (50.dp de alto y corner 12.dp)
            Button(
                onClick = { /* Acción registrar usuario */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorNaranjaUnab
                )
            ) {
                Text(
                    text = "Registrarse",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}