package com.mrh.misnotas

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mrh.misnotas.data.database.AppDatabase
import com.mrh.misnotas.data.entity.NotasEntity
import com.mrh.misnotas.data.repository.NotasRepository
import com.mrh.misnotas.ui.theme.MisNotasTheme
import com.mrh.misnotas.ui.viewmodel.NotasViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MisNotasTheme {
                NotasApp()
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun NotasApp( modifier: Modifier = Modifier){
    val context = LocalContext.current

    val viewModel = NotasViewModel(
        notasRepository = NotasRepository(
            notasDao = AppDatabase.getInstance(context = context).notasDao()
        )
    )

    val listaNotas = viewModel.notasState.collectAsStateWithLifecycle()

    var isDialogVisible by remember {
        mutableStateOf(false)
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { isDialogVisible = !isDialogVisible}) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = modifier.padding(innerPadding).padding(horizontal = 16.dp)

        ) {
            items(items = listaNotas.value) { nota ->
                Text(text = nota.titulo)
            }
        }
        if (isDialogVisible) {
            AddNotaDialog(onDismiss = { isDialogVisible = false }, onConfirm = { nota ->
                viewModel.addNota(nota)
                isDialogVisible = false
            })
        }
    }
}


@Composable
fun AddNotaDialog(onDismiss: () -> Unit, onConfirm: (NotasEntity) -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var contenido by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        // Usamos un Card o Surface para que el diálogo tenga forma y color
        Card(
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Nuevo Contacto",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                TextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Titulo") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.padding(8.dp))

                TextField(
                    value = contenido,
                    onValueChange = { contenido = it },
                    label = { Text("Contenido") },
                    singleLine = true,
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.padding(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancelar")
                    }
                    Button(
                        onClick = {
                            if (titulo.isNotBlank() && contenido.isNotBlank()) {
                                onConfirm(NotasEntity(titulo = titulo, contenido = contenido))
                            }
                        },
                        enabled = titulo.isNotBlank() && contenido.isNotBlank()
                    ) {
                        Text("Añadir")
                    }
                }
            }
        }
    }
}