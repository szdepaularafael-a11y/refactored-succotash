package com.nexus.cloudcore

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(8, 11, 16)
    private val panel = Color.rgb(18, 24, 33)
    private val lime = Color.rgb(183, 255, 53)
    private val muted = Color.rgb(155, 169, 183)
    private lateinit var root: LinearLayout
    private var current = "Overview"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        render()
    }

    private fun render() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(18), dp(16), dp(18), dp(12))
        }
        root.addView(text("NEXUS  /  CLOUDCORE X", 12, lime, true))
        root.addView(text("Seu Android virtual.\nSua infraestrutura.", 27, Color.WHITE, true).apply {
            setPadding(0, dp(8), 0, dp(8))
        })
        root.addView(text("PLATAFORMA DE SESSÕES ANDROID NA NUVEM", 10, muted, true))
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(18), 0, dp(12))
        }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        when (current) {
            "Overview" -> overview(content)
            "Virtual Device" -> virtualDevice(content)
            "Profiles" -> profiles(content)
            "Tools" -> tools(content)
            "Settings" -> settings(content)
        }

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, 0)
        }
        listOf("Overview", "Virtual Device", "Profiles", "Tools", "Settings").forEach { item ->
            val b = Button(this).apply {
                text = when(item) { "Overview" -> "Home"; "Virtual Device" -> "Cloud"; else -> item }
                textSize = 9f
                isAllCaps = false
                setTextColor(if (current == item) lime else muted)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener { current = item; render() }
                minWidth = 0; minimumWidth = 0
                setPadding(dp(3), 0, dp(3), 0)
            }
            nav.addView(b, LinearLayout.LayoutParams(0, dp(48), 1f))
        }
        root.addView(nav)
        setContentView(root)
    }

    private fun overview(host: LinearLayout) {
        card(host, "CORE STATUS", "LOCAL DASHBOARD READY", "O app está instalado, mas nenhum servidor de Android virtual está conectado.")
        card(host, "VIRTUAL DEVICE", "Nenhuma sessão ativa", "Uma máquina Android remota exige um provedor compatível ou um backend próprio.")
        card(host, "SESSION MANAGER", "Preparado para integração", "Arquitetura inicial para autenticação, sessões, perfis e conexão remota.")
        heading(host, "MÓDULOS DO PROJETO")
        listRow(host, "01", "Session Control", "Criar, iniciar e encerrar sessões via API")
        listRow(host, "02", "Device Profiles", "Salvar perfis de sessão localmente nesta versão")
        listRow(host, "03", "Remote Stream", "Ponto de integração futuro para vídeo e entrada remotos")
        listRow(host, "04", "Provider Adapter", "Camada para integrar uma API de nuvem autorizada")
    }

    private fun virtualDevice(host: LinearLayout) {
        heading(host, "VIRTUAL DEVICE CENTER")
        card(host, "ESTADO DA CONEXÃO", "DESCONECTADO", "Ainda não há endpoint, credenciais nem provedor configurados. Nenhuma máquina virtual será simulada como se estivesse funcionando.")
        card(host, "O QUE FALTA PARA CONECTAR", "API + sessão remota", "Precisamos definir um provedor ou servidor próprio que ofereça Android remoto, autenticação, streaming e comandos de entrada.")
        action(host, "Ver requisitos de integração") {
            Toast.makeText(this, "Consulte docs/ARQUITETURA_E_INTEGRACAO.md no projeto.", Toast.LENGTH_LONG).show()
        }
    }

    private fun profiles(host: LinearLayout) {
        heading(host, "DEVICE PROFILES")
        card(host, "PERFIL PADRÃO", "Android Cloud / Default", "Modelo de configuração local. Ainda não representa uma máquina virtual real.")
        action(host, "Criar perfil de exemplo") {
            Toast.makeText(this, "O gerenciamento persistente de perfis será adicionado na próxima etapa.", Toast.LENGTH_LONG).show()
        }
    }

    private fun tools(host: LinearLayout) {
        heading(host, "SYSTEM TOOLS")
        listRow(host, "A", "Connection Diagnostics", "Estado local do cliente")
        listRow(host, "B", "Session Logs", "Registro de eventos a implementar")
        listRow(host, "C", "Provider Health", "Disponível após configurar uma API real")
        listRow(host, "D", "Security", "Sem credenciais embutidas no aplicativo")
        card(host, "SEGURANÇA", "Sem root local", "Este cliente não promete modificar o sistema Android do telefone nem executar um emulador completo localmente.")
    }

    private fun settings(host: LinearLayout) {
        heading(host, "PLATFORM SETTINGS")
        card(host, "BUILD", "NEXUS CLOUDCORE X · 0.1.0", "Protótipo nativo Android preparado para compilação por GitHub Actions.")
        card(host, "BACKEND", "Não configurado", "Não coloque tokens secretos dentro do APK. Use um backend seguro para guardar credenciais e emitir sessões.")
        action(host, "Mostrar informações do projeto") {
            Toast.makeText(this, "Application ID: com.nexus.cloudcore", Toast.LENGTH_LONG).show()
        }
    }

    private fun heading(host: LinearLayout, title: String) {
        host.addView(text(title, 11, lime, true).apply { setPadding(0, dp(10), 0, dp(10)) })
    }

    private fun card(host: LinearLayout, eyebrow: String, title: String, body: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = rounded(panel, 18, Color.rgb(39, 50, 62))
        }
        box.addView(text(eyebrow, 10, lime, true))
        box.addView(text(title, 17, Color.WHITE, true).apply { setPadding(0, dp(7), 0, dp(5)) })
        box.addView(text(body, 12, muted, false))
        val lp = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) }
        host.addView(box, lp)
    }

    private fun listRow(host: LinearLayout, code: String, title: String, detail: String) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = rounded(Color.rgb(13, 18, 25), 14, Color.rgb(30, 39, 49))
        }
        row.addView(text(code, 13, lime, true), LinearLayout.LayoutParams(dp(28), -2))
        val col = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        col.addView(text(title, 14, Color.WHITE, true))
        col.addView(text(detail, 11, muted, false).apply { setPadding(0, dp(3), 0, 0) })
        row.addView(col, LinearLayout.LayoutParams(0, -2, 1f))
        host.addView(row, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8) })
    }

    private fun action(host: LinearLayout, label: String, callback: () -> Unit) {
        val button = Button(this).apply {
            text = label
            isAllCaps = false
            setTextColor(Color.BLACK)
            textSize = 13f
            background = rounded(lime, 14, lime)
            setOnClickListener { callback() }
        }
        host.addView(button, LinearLayout.LayoutParams(-1, dp(52)).apply { topMargin = dp(8); bottomMargin = dp(10) })
    }

    private fun text(value: String, size: Int, color: Int, bold: Boolean): TextView = TextView(this).apply {
        text = value
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
        gravity = Gravity.START
        includeFontPadding = true
    }

    private fun rounded(color: Int, radius: Int, stroke: Int): GradientDrawable = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
        setStroke(dp(1), stroke)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
