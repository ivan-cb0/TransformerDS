# Datos de TransformerDS

## Track D incluido · MASSIVE 1.1

Subconjunto didáctico de **MASSIVE 1.1**


| Intención | Train | Valid | Test |
|---|---:|---:|---:|
| `alarm_set` | 160 | 31 | 40 |
| `calendar_set` | 160 | 32 | 48 |
| `cooking_recipe` | 160 | 32 | 48 |
| `email_sendemail` | 160 | 32 | 48 |
| `play_music` | 160 | 32 | 48 |
| `weather_query` | 160 | 32 | 48 |
| **Total** | **960** | **191** | **280** |

Se preservan las particiones oficiales `train`, `dev` y `test`. El importador filtra las seis intenciones, reordena cada partición con una semilla fija, limita los tamaños por clase y descarta textos normalizados repetidos. Se exportan ID, texto e intención. `pretrain.txt` contiene 6 000 textos sin etiquetas de otras intenciones de la partición oficial train. De ellos, 5 975 tenían al menos un token enmascarable con el vocabulario seleccionado. El importador prepara el corpus antes de filtrar validación y test y evita repetir sus textos en esas particiones.

