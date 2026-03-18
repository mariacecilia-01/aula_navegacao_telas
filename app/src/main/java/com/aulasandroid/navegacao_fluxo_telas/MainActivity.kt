package com.aulasandroid.navegacao_fluxo_telas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aulasandroid.navegacao_fluxo_telas.screens.LoginScreen
import com.aulasandroid.navegacao_fluxo_telas.screens.MenuScreen
import com.aulasandroid.navegacao_fluxo_telas.screens.PedidoScreen
import com.aulasandroid.navegacao_fluxo_telas.screens.PerfilScreen
import com.aulasandroid.navegacao_fluxo_telas.ui.theme.Navegacao_fluxo_telasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navegacao_fluxo_telasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        exitTransition = {
                            slideOutOfContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween (1000)
                            ) + fadeOut(animationSpec = tween(1000))
                        },
                        enterTransition = {
                            slideIntoContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween (1000)
                            )
                        }
                    ){
                        composable(route = "login",
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(1000)
                                )
                            }
                            ) {
                            LoginScreen(navController)
                        }

                        composable(route = "menu") {MenuScreen(navController)}

                        composable(route = "perfil/{nome}/{idade}",
                            arguments = listOf(
                                navArgument("nome"){
                                    type = NavType.StringType
                                },
                                navArgument("idade"){
                                    type = NavType.IntType
                                }
                            )
                            ) { navBackStackEntry ->
                            val nome = navBackStackEntry.arguments?.getString("nome")

                            val idade = navBackStackEntry.arguments?.getInt("idade")

                            PerfilScreen(navController, nome = nome!!, idade = idade!!)
                        }

                        composable(route = "pedidos?numeroPedido={numeroPedido}",
                            arguments = listOf(navArgument("numeroPedido"){
                                defaultValue = "Sem pedidos"
                            })
                        )
                        {
                            val numeroPedido = it.arguments?.getString("numeroPedido")
                            PedidoScreen(navController, numeroPedido = numeroPedido!!)
                        }
                    }
//                    LoginScreen()
//                    MenuScreen()
//                    PerfilScreen()
//                    PedidoScreen()
                }
            }
        }
    }
}

