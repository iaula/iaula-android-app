package com.aurelio.baldor.feature_home.presentation.screens.home

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.aurelio.baldor.core.R
import com.aurelio.baldor.core.components.navigationbottonbar.NavigationBottomBar
import com.aurelio.baldor.feature_home.presentation.components.cards.AsistenciaDto
import com.aurelio.baldor.feature_home.presentation.components.cards.AttendanceDelay
import com.aurelio.baldor.feature_home.presentation.components.cards.AttendancePresent
import com.aurelio.baldor.feature_home.presentation.components.cards.ChildrenCard
import com.aurelio.baldor.feature_home.presentation.components.cards.ChildrenDto
import com.aurelio.baldor.feature_home.presentation.components.cards.CommunicationCard
import com.aurelio.baldor.feature_home.presentation.components.cards.CommunicationDto
import com.aurelio.baldor.feature_home.presentation.components.cards.MenuCard
import com.aurelio.baldor.feature_home.presentation.components.cards.MenuDto
import com.aurelio.baldor.feature_home.presentation.components.cards.NonAttendance
import com.aurelio.baldor.feature_home.presentation.components.cards.WithoutAttendance
import org.koin.androidx.compose.koinViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun HomeScreen(navController: NavController) {
    val viewModel: HomeViewModel = koinViewModel()
    val uiState by viewModel.uiState.collectAsState()

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"

    val childrenList = remember(uiState.hijos) {
        uiState.hijos.map {
            ChildrenDto(
                codigo = it.id_estudiante,
                name = it.nombres,
                grade = it.grado_actual ?: "-",
                gender = it.sexo,
                id = it.id_persona
            )
        }
    }

    var selectedChildId by remember(childrenList) {
        mutableStateOf(
            childrenList.firstOrNull()?.id ?: 0
        )
    }

    Row(modifier = Modifier.fillMaxSize()) {
        if (isLandscape) {
            NavigationBottomBar(navController, currentRoute, isLandscape = true)
        }

        Scaffold(
            modifier = Modifier
                .weight(1f)
                .safeDrawingPadding(),
            topBar = {
                Box(modifier = Modifier.background(colorResource(R.color.secondary))) {
                    TopBarContent(uiState)
                }
            },
            bottomBar = {
                if (!isLandscape) {
                    NavigationBottomBar(navController, currentRoute, isLandscape = false)
                }
            }
        ) { innerPadding ->
            if (isLandscape) {
                Row(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .background(White)
                ) {
                    if (uiState.userData?.role == 4) {
                        Column(
                            modifier = Modifier
                                .weight(0.25f)
                                .fillMaxHeight()
                                .verticalScroll(rememberScrollState())
                                .padding(16.dp)
                        ) {
                            SectionChildren(
                                children = childrenList,
                                selectedId = selectedChildId,
                                isVertical = true,
                                onChildSelected = { child ->
                                    selectedChildId = child.id
                                    viewModel.onChildSelected(child)
                                }
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(0.75f)
                            .fillMaxHeight()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        HomeBodyContent(uiState)
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .background(White)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    // 👨‍👩‍👧‍👦 Sección hijos con scroll horizontal (Solo en portrait)
                    if (uiState.userData?.role == 4) {
                        SectionChildren(
                            children = childrenList,
                            selectedId = selectedChildId,
                            onChildSelected = { child ->
                                selectedChildId = child.id
                                viewModel.onChildSelected(child)
                            })

                        Spacer(modifier = Modifier.height(16.dp))
                    }

                    HomeBodyContent(uiState)
                }
            }
        }
    }
}

@Composable
fun HomeBodyContent(uiState: HomeState) {
    if (uiState.userData?.role == 4) {
        if (uiState.asistencia != null) {
            // 🕒 Sección Asistencia
            val parser = SimpleDateFormat("yyyy-MM-dd", Locale.US)
            val localeEs = Locale.forLanguageTag("es-ES")
            val formatter = SimpleDateFormat("EEEE, dd MMMM yyyy", localeEs)
            val fechaUs = parser.parse(uiState.asistencia!!.fecha) ?: ""
            val fechaEs = formatter.format(fechaUs)
            val fecha = fechaEs.split(" ").joinToString(" ") { palabra ->
                if (palabra.length > 3) {
                    palabra.replaceFirstChar { it.uppercase() }
                } else {
                    palabra
                }
            }

            SectionAttendace(
                AsistenciaDto(
                    estado = uiState.asistencia!!.estado ?: "P",
                    fecha = fecha,
                    hora_inicio = uiState.asistencia!!.horing ?: "-",
                    hora_fin = uiState.asistencia!!.horsal ?: "-"
                )
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        // 📊 Sección botones (Notas, Incidencias, Asistencia) con scroll horizontal
        SectionMenu()

        Spacer(modifier = Modifier.height(16.dp))
    }

    // 📌 Sección Comunicados con scroll horizontal
    SectionCommunication(
        listOf(
            CommunicationDto(
                "Reunión de padres",
                ImageVector.vectorResource(R.drawable.ic_volume)
            ),
            CommunicationDto(
                "Libretas 2do bimestre",
                ImageVector.vectorResource(R.drawable.ic_document)
            ),
            CommunicationDto(
                "Cierre de bimestre",
                ImageVector.vectorResource(R.drawable.ic_calendar_star)
            )
        )
    )
}


@Composable
fun TopBarContent(uiState: HomeState) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.logo_complete),
            contentDescription = "Logo",
            modifier = Modifier.size(50.dp)
        )

        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                modifier = Modifier.size(25.dp),
                shape = CircleShape,
                color = colorResource(R.color.third)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = uiState.userData?.username?.split(" ")
                            ?.filter { it.isNotEmpty() }
                            ?.map { it.first() }
                            ?.joinToString("") ?: "",
                        color = colorResource(R.color.secondary),
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "¡Hola, ${uiState.userData?.username}!",
                color = White,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 14.sp,
                textAlign = TextAlign.Center

            )
        }

        Box {
            Surface(
                modifier = Modifier.size(20.dp),
                shape = CircleShape,
                color = colorResource(R.color.fourth)
            ) {}
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = "Notificaciones",
                tint = White,
                modifier = Modifier
                    .size(20.dp)
                    .padding(2.dp),
            )
            Surface(
                color = Color.Red,
                shape = CircleShape,
                modifier = Modifier
                    .size(10.dp)
                    .padding(2.dp)
                    .align(Alignment.TopEnd)
                    .border(1.dp, White, CircleShape)
            ) {}
        }
    }
}

@Composable
fun SectionChildren(
    children: List<ChildrenDto>,
    selectedId: Int,
    isVertical: Boolean = false,
    onChildSelected: (ChildrenDto) -> Unit
) {
    Column {
        Text(
            "Seleccionar hijo(a)",
            style = MaterialTheme.typography.titleMedium,
            color = colorResource(
                R.color.secondary
            ), fontWeight = FontWeight.Bold
        )
        if (isVertical) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                children.forEach { child ->
                    val isSelected = child.id == selectedId
                    Box(modifier = Modifier.clickable { onChildSelected(child) }) {
                        ChildrenCard(child, isSelected)
                    }
                }
            }
        } else {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(children) { child ->
                    val isSelected = child.id == selectedId
                    Box(modifier = Modifier.clickable { onChildSelected(child) }) {
                        ChildrenCard(child, isSelected)
                    }
                }
            }
        }
    }
}

@Composable
fun SectionAttendace(asistenciaDto: AsistenciaDto) {
    Column {
        Text(
            "Asistencia", style = MaterialTheme.typography.titleMedium, color = colorResource(
                R.color.secondary
            ), fontWeight = FontWeight.Bold
        )
        when (asistenciaDto.estado) {
            "P" -> AttendancePresent(asistenciaDto)
            "TI" -> AttendanceDelay(asistenciaDto)
            "TJ" -> AttendanceDelay(asistenciaDto)
            "FI" -> NonAttendance(asistenciaDto)
            "FJ" -> NonAttendance(asistenciaDto)
            else -> WithoutAttendance(asistenciaDto)
        }
    }
}

@Composable
fun SectionMenu() {
    val menuOptionsList = listOf(
        MenuDto("Notas", ImageVector.vectorResource(R.drawable.ic_notes)),
        MenuDto("Incidencias", ImageVector.vectorResource(R.drawable.ic_warning)),
        MenuDto("Asistencia", ImageVector.vectorResource(R.drawable.ic_calendar)),
        MenuDto("Pagos", ImageVector.vectorResource(R.drawable.ic_warning)),
    )

    val pagedList = remember(menuOptionsList) { menuOptionsList.chunked(3) }
    val pagerState = rememberPagerState(pageCount = { pagedList.size })

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(White)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { pageIndex ->
            // Cada página ahora es una fila con sus elementos
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                pagedList[pageIndex].forEach { option ->
                    // Usamos weight(1f) para que los 3 ocupen el mismo espacio
                    Box(modifier = Modifier.weight(1f)) {
                        MenuCard(option = option)
                    }
                }

                // Rellenar espacios vacíos si la última página tiene menos de 3
                if (pagedList[pageIndex].size < 3) {
                    repeat(3 - pagedList[pageIndex].size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        // Indicadores inferiores
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(pagedList.size) { index ->
                val isSelected = pagerState.currentPage == index
                val color =
                    if (isSelected) colorResource(R.color.secondary) else colorResource(R.color.third)

                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width = if (isSelected) 16.dp else 13.dp, height = 8.dp)
                        .background(color, CircleShape)
                )
            }
        }
    }
}

@Composable
fun SectionCommunication(lista: List<CommunicationDto>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Encabezado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Comunicados",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(R.color.secondary)
                )
            )
            Text(
                text = "Ver todo",
                style = TextStyle(
                    fontSize = 16.sp,
                    textDecoration = TextDecoration.Underline,
                    color = colorResource(R.color.text_third)
                ),
                modifier = Modifier.clickable() { /* Acción */ }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista Horizontal
        LazyRow(
            contentPadding = PaddingValues(end = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(lista) { item ->
                CommunicationCard(item)
            }
        }
    }
}
