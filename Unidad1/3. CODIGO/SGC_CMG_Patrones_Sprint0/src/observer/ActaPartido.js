class EventoPartido {
  constructor(idEvento, minuto, tipo, descripcion) {
    this.idEvento = idEvento;
    this.minuto = minuto;
    this.tipo = tipo;
    this.descripcion = descripcion;
  }
}

class ActaPartido {
  constructor(idActa, equipoLocal, equipoVisitante) {
    this.idActa = idActa;
    this.equipoLocal = equipoLocal;
    this.equipoVisitante = equipoVisitante;
    this.golesLocal = 0;
    this.golesVisitante = 0;
    this.fechaCierre = null;
    this.observaciones = "";
    this.cerrada = false;
    this.eventos = [];
    this.observadores = [];
  }

  registrarEvento(evento) {
    if (this.cerrada) throw new Error("El acta ya esta cerrada.");
    this.eventos.push(evento);
    if (evento.tipo === "GOL_LOCAL") this.golesLocal++;
    if (evento.tipo === "GOL_VISITANTE") this.golesVisitante++;
  }

  suscribir(observador) {
    if (observador && !this.observadores.includes(observador)) {
      this.observadores.push(observador);
    }
  }

  desuscribir(observador) {
    this.observadores = this.observadores.filter((o) => o !== observador);
  }

  notificarCierre() {
    for (const obs of this.observadores) {
      obs.alCerrarActa(this);
    }
  }

  cerrarActa(observaciones = "") {
    this.observaciones = observaciones;
    this.fechaCierre = new Date().toISOString();
    this.cerrada = true;
    this.notificarCierre();
  }
}

module.exports = { EventoPartido, ActaPartido };
