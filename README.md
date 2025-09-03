# 🔦 Microaplicativo de Lanterna - Controle Total

Este é o menor aplicativo Android possível para controlar a lanterna do dispositivo. O aplicativo executa uma ação única (liga/desliga a lanterna) e se fecha imediatamente, garantindo zero consumo de bateria.

## ✨ Características

- **Microaplicativo**: Apenas 1 arquivo Kotlin principal
- **Sem interface**: Não há tela visível
- **Ação única**: Liga/desliga a lanterna e fecha
- **Zero bateria**: Não consome bateria após a execução
- **Ícone personalizado**: Lanterna customizada na tela inicial
- **Toggle inteligente**: Lembra o estado anterior da lanterna

## 🚀 Como Funciona

1. **Toque no ícone** → Aplicativo abre instantaneamente
2. **Detecta estado** → Verifica se lanterna está ligada/desligada via SharedPreferences
3. **Alterna estado** → Liga se desligada, desliga se ligada
4. **Fecha imediatamente** → `finish()` é chamado automaticamente
5. **Zero consumo** → Nenhum processo em background

## Estrutura do Projeto

```
FlashlightApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/flashlightapp/
│   │   │   └── MainActivity.kt          # Lógica principal
│   │   ├── res/
│   │   │   ├── drawable/                # Ícones
│   │   │   ├── mipmap-anydpi-v26/       # Ícones adaptativos
│   │   │   └── values/                  # Strings e temas
│   │   └── AndroidManifest.xml          # Permissões e configurações
│   └── build.gradle                     # Dependências
├── build.gradle                         # Configuração do projeto
└── settings.gradle                      # Configurações do Gradle
```

## Permissões Necessárias

- `CAMERA`: Necessária para acessar o hardware da câmera
- `FLASHLIGHT`: Permissão específica para controlar a lanterna

## 📱 Como Compilar

1. **Abra o projeto** no Android Studio
2. **Sincronize** as dependências do Gradle
3. **Compile o APK** (Build → Build Bundle(s) / APK(s) → Build APK(s))
4. **Instale** no dispositivo Android

## 🎯 Como Usar

1. **Instale o APK** no dispositivo
2. **Toque no ícone** "Lanterna" na tela inicial
3. **Lanterna alterna** automaticamente (liga/desliga)
4. **App fecha sozinho** - zero consumo de bateria

## 📥 Download

- **APK Release**: [Download aqui](https://github.com/seu-usuario/flashlight-app/releases)
- **Código Fonte**: Clone este repositório

## Vantagens

- **Eficiência**: Zero consumo de bateria após uso
- **Simplicidade**: Uma única ação por toque
- **Velocidade**: Execução instantânea
- **Confiabilidade**: Sem processos em background
- **Compatibilidade**: Funciona em Android 5.0+ (API 21+)

## Código Principal

O arquivo `MainActivity.kt` contém toda a lógica:

```kotlin
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Não define layout - aplicativo sem interface
        cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        
        try {
            cameraId = cameraManager.cameraIdList[0]
            toggleFlashlight()
        } catch (e: Exception) {
            Log.e("FlashlightApp", "Erro: ${e.message}")
        } finally {
            finish() // Fecha o aplicativo imediatamente
        }
    }
    
    private fun toggleFlashlight() {
        // Alterna o estado da lanterna
        cameraManager.setTorchMode(cameraId, !isFlashOn)
    }
}
```

Este é o microaplicativo mais eficiente possível para controle de lanterna em Android.
