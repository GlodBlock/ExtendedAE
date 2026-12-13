---
navigation:
  parent: appflux/appflux-index.md
  title: Acceso de flujo
  icon: appflux:flux_accessor
categories:
- flux accessor
item_ids:
- appflux:flux_accessor
- appflux:part_flux_accessor
---

# Acceso de flujo

<Row>
<BlockImage id="appflux:flux_accessor" scale="8"></BlockImage>
<GameScene zoom="8" background="transparent">
  <ImportStructure src="../structure/flux_accessor.snbt"></ImportStructure>
</GameScene>
</Row>

El acceso de flujo puede introducir o extraer la energía almacenada en tu red ME. Por defecto no tiene límites de entrada/salida, aunque
se pueden cambiar en la configuración de Applied Flux.

Tiene un modo rápido y un modo normal. En el modo rápido envía energía cada tick, lo que puede causar lag si se usa mucho.
En el modo normal envía energía según la energía almacenada en el destino, lo que no causa problemas de lag.

* Nota: la "energía" de la que se habla aquí es el FE almacenado en tus [celdas de almacenamiento de FE](./flux_cells.md), no la energía de las
[celdas de energía](ae2:items-blocks-machines/energy_cells.md).
