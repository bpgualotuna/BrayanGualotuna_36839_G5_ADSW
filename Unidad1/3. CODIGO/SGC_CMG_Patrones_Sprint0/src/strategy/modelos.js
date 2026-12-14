class Equipo {
  constructor(idEquipo, nombre, colorUniforme, estadoAdmision = "Aprobado") {
    this.idEquipo = idEquipo;
    this.nombre = nombre;
    this.colorUniforme = colorUniforme;
    this.estadoAdmision = estadoAdmision;
  }
}

class Partido {
  constructor(idPartido, local, visitante) {
    this.idPartido = idPartido;
    this.local = local;
    this.visitante = visitante;
    this.cancha = null;
    this.fechaHora = null;
    this.golesLocal = 0;
    this.golesVisitante = 0;
    this.estado = "Pendiente";
  }

  programar(cancha, fechaHora) {
    this.cancha = cancha;
    this.fechaHora = fechaHora;
    this.estado = "Programado";
  }

  finalizar(golesLocal, golesVisitante) {
    this.golesLocal = golesLocal;
    this.golesVisitante = golesVisitante;
    this.estado = "Finalizado";
  }
}

module.exports = { Equipo, Partido };
