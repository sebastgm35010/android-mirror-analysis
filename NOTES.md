# CarbitLink / EasyConnection 6.0.0 – notas de ingeniería inversa

Paquete: `net.easyconn.carman.wws`. Decompilado con jadx en `out/sources` (código) y `res/resources` (manifest, recursos, libs nativas). El código Java está ofuscado (clases `a`, `b0`, `s`...); los nombres útiles están en `net/easyconn/carman/**`.

## Transporte móvil ↔ auto
1. **USB Accessory (AOA)**: `AccessoryManager.java`. El filtro (`res/xml/accessory_filter.xml`) es `manufacturer="Carbit" model="CarbitDriverOversea" version="1"`. El móvil actúa de accesorio y el head unit de host. Con `usbManager.openAccessory()` obtiene un `ParcelFileDescriptor` y se lo pasa al nativo con `JAdbd.initJAdbd(fd, ...)`.
2. **libjadbd.so / libEPSDK.so** (namespace C++ `CarbitEPSDK`, clases `SockStream`, `Packet`, agente tipo ADB: `[aoa]buildConnection`, `[ADBD]`). Es un multiplexor tipo ADB sobre el canal USB. Abre sockets TCP o locales por canal (`createTcpSock` y `createLocalSock`). Lleva OpenSSL 1.1.1d embebido, así que probablemente el canal va cifrado.
3. **Wi-Fi**: `SocketService.java` hace `new ServerSocket(5901, 1000)`. También hay soporte Wi-Fi Direct (`server/WifiDirectAdapter`, bit 128 de `supportFunction`) y BLE/Bluetooth (`carman/ble`, `bridge/Ble*`, `module_ble_protocol`) para descubrimiento y emparejamiento.
4. **Protocolo de control**: paquetes `ECP_C2P_*` en `net/easyconn/carman/sdk_communication/` (`C2P`, `P2C`). `s.java` (46 KB), `b0.java` y `h0.java` hacen el handshake y despachan mensajes. `PXCKeepAliveService` mantiene la conexión. `b0` lee `transportType` y las banderas `supportConnect` y `supportFunction` negociadas con el head unit.
5. **Red por SOCKS5**: `ecsocksserver/SocksService` y `libECSocksServer.so`. El móvil comparte su internet con el auto mediante un proxy SOCKS5 y un servidor DNS.

## Pipeline de video
1. `TrueMirrorService`: foreground service que recibe el resultado de MediaProjection y lo guarda en `common/base/MediaProjectionKeeper`.
2. `MediaProjectionKeeper.createVirtualDisplay("Split-Mirror", ...)`. También hay virtual displays "ext-display" (`common/base/f1.java`, `p.java`) para apps en una pantalla virtual (VM, `vm2`, TwinSpace) en lugar de la pantalla física. Las dimensiones y el DPI salen del `ECP_C2P_CLIENT_INFO` que manda el auto.
3. Codificación (dos rutas):
   - Hardware: `carman/w.java` usa `MediaCodec` H.264. Parámetros: baja latencia, `i-frame-interval=3`, `repeat-previous-frame-after=100000`, QP 18–22 en Qualcomm (ajustes `vendor.qti-ext-*`), bitrate configurable y modo CBR en algunos modelos.
   - Software: `JNICodec` → `libJNICodec.so` (FFmpeg 4.3.7 + libx264). Funciones `initEncoder`, `encodeYUVFrame` y `encodeFrame`. Entrada YUV (w*h*3/2). La conversión RGB→YUV con NEON está en `JAdbd.convertRGBFormatToYUV`.
4. Los NAL H.264 se empaquetan en `Packet` y salen por el canal USB/Wi-Fi (`SockStream.sendDown`).
5. **Entrada táctil** vuelve del auto por el protocolo ECP. Se inyecta con accesibilidad (`AccessibilityResultService`) o con MirrorPresentation. Mirar `common/base/touchEvent` y `carman/mirror/`.
6. Audio: `RECORD_AUDIO`, libs `libflacJNI` y decoders AAC en FFmpeg. Hay `MusicService`, `SpeechService` y manejo de llamadas.

## Extras
- `com.carbit.carboxcore` (`libcarbitcarbox.so`, `ProxyActivity.P0..Pn`, `DaemonService`): sandbox de apps virtuales tipo VirtualApp, con hooks (`shadowhook`, `bytehook`).
- Mapas: Mapbox, Google Maps, y SDK HUD (`libhud_protocol.so`).
- Supuestos no confirmados: el cifrado exacto del canal, el formato de cabecera de `Packet` y el id de mensaje de video siguen sin confirmar. Faltan por analizar `libEPSDK.so` en Ghidra y un trace dinámico con Frida.

## Próximos pasos sugeridos
- Abrir `libEPSDK.so` (arm64) en Ghidra y buscar `Packet`, `SockStream` y las constantes de cabecera.
- Leer `sdk_communication/s.java`, `b0.java` y el paquete `C2P` para enumerar los comandos.
- Captura USB (usbmon) o `adb logcat -s PXCForCar TrueMirrorService` con el app en un móvil real.
