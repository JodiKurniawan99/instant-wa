package com.example.instantwa.ui.screens

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.instantwa.R
import com.example.instantwa.ui.theme.InstantWATheme
import com.example.instantwa.ui.viewmodel.InstantWAViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: InstantWAViewModel,
    onNavigateToScanner: () -> Unit
) {
    val phoneNumber by viewModel.phoneNumber.collectAsStateWithLifecycle()
    val message by viewModel.message.collectAsStateWithLifecycle()
    val templates by viewModel.templates.collectAsStateWithLifecycle()
    
    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var dialogTemplateText by remember { mutableStateOf("") }
    
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Resource strings
    val whatsappNotInstalled = stringResource(R.string.whatsapp_not_installed)
    val invalidNumberToast = stringResource(R.string.invalid_number_toast)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        stringResource(R.string.home_title),
                        fontWeight = FontWeight.ExtraBold,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Nature Header - Expressive Hero Section
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .aspectRatio(16f / 9f)
//                    .clip(RoundedCornerShape(28.dp)),
//                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
//                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
//            ) {
//                AsyncImage(
//                    model = "https://images.unsplash.com/photo-1473448912268-2022ce9509d8?q=80&w=1000&auto=format&fit=crop",
//                    contentDescription = "Tranquil Forest Path",
//                    modifier = Modifier.fillMaxSize(),
//                    contentScale = ContentScale.Crop
//                )
//            }
//
//            Spacer(modifier = Modifier.height(32.dp))

//            Text(
//                text = stringResource(R.string.home_headline),
//                style = MaterialTheme.typography.displaySmall.copy(
//                    fontWeight = FontWeight.Bold,
//                    lineHeight = 40.sp
//                ),
//                color = MaterialTheme.colorScheme.onSurface,
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            Text(
//                text = stringResource(R.string.home_description),
//                style = MaterialTheme.typography.bodyLarge,
//                color = MaterialTheme.colorScheme.onSurfaceVariant,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(top = 12.dp)
//            )
//
//            Spacer(modifier = Modifier.height(40.dp))

            // Input Section
            OutlinedTextField(
                value = phoneNumber,
                onValueChange = { input ->
                    // Allow digits, plus sign, and common formatting characters like spaces, dashes, parentheses
                    if (input.all { it.isDigit() || it == '+' || it == ' ' || it == '-' || it == '(' || it == ')' }) {
                        viewModel.updatePhoneNumber(input)
                    }
                },
                label = { Text(stringResource(R.string.phone_number_label)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                placeholder = { Text(stringResource(R.string.phone_number_placeholder)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                supportingText = {
                    Text(stringResource(R.string.phone_number_supporting_text))
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Message Section (Optional)
            OutlinedTextField(
                value = message,
                onValueChange = { viewModel.updateMessage(it) },
                label = { Text(stringResource(R.string.message_label)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                placeholder = { Text(stringResource(R.string.message_placeholder)) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                )
            )

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                Row {
                    TextButton(onClick = { showAddDialog = true }) {
                        Text(stringResource(R.string.add_template))
                    }
                    TextButton(onClick = { showBottomSheet = true }) {
                        Text(stringResource(R.string.choose_template))
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Primary Action: Message on WhatsApp
            Button(
                onClick = {
                    var sanitizedNumber = phoneNumber.filter { it.isDigit() || it == '+' }
                    
                    // Indonesian logic: change leading '0' to '+62'
                    if (sanitizedNumber.startsWith("0")) {
                        sanitizedNumber = "+62" + sanitizedNumber.substring(1)
                    }

                    if (sanitizedNumber.isNotEmpty()) {
                        var url = "https://api.whatsapp.com/send?phone=${sanitizedNumber.replace("+", "")}"
                        if (message.isNotBlank()) {
                            url += "&text=${Uri.encode(message)}"
                        }
                        val intent = Intent(Intent.ACTION_VIEW).apply {
                            data = Uri.parse(url)
                        }
                        try {
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            Toast.makeText(context, whatsappNotInstalled, Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(context, invalidNumberToast, Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
            ) {
                Icon(Icons.Rounded.Send, contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(stringResource(R.string.message_on_whatsapp), fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Secondary Action: Scan
            FilledTonalButton(
                onClick = onNavigateToScanner,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                Icon(Icons.Rounded.CameraAlt, contentDescription = null, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(stringResource(R.string.scan_from_camera), fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }
            
            Spacer(modifier = Modifier.height(48.dp))
        }

        if (showAddDialog) {
            AlertDialog(
                onDismissRequest = { 
                    showAddDialog = false
                    dialogTemplateText = ""
                },
                title = { Text(stringResource(R.string.add_template)) },
                text = {
                    OutlinedTextField(
                        value = dialogTemplateText,
                        onValueChange = { dialogTemplateText = it },
                        placeholder = { Text(stringResource(R.string.new_template_placeholder)) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.addTemplate(dialogTemplateText)
                            dialogTemplateText = ""
                            showAddDialog = false
                        },
                        enabled = dialogTemplateText.isNotBlank()
                    ) {
                        Text(stringResource(R.string.save_template))
                    }
                },
                dismissButton = {
                    TextButton(onClick = { 
                        showAddDialog = false
                        dialogTemplateText = ""
                    }) {
                        Text(stringResource(android.R.string.cancel))
                    }
                }
            )
        }

        if (showBottomSheet) {
            ModalBottomSheet(
                onDismissRequest = { 
                    showBottomSheet = false
                },
                sheetState = sheetState
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 32.dp, start = 24.dp, end = 24.dp)
                ) {
                    Text(
                        stringResource(R.string.templates_title),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )

                    if (templates.isEmpty()) {
                        Text(
                            stringResource(R.string.no_templates),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    } else {
                        templates.forEach { template ->
                            Surface(
                                onClick = {
                                    viewModel.updateMessage(template)
                                    showBottomSheet = false
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            ) {
                                Text(
                                    template,
                                    modifier = Modifier.padding(16.dp),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
