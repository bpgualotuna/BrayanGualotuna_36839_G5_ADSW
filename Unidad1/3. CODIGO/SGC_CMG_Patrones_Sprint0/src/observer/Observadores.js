class TablaPosiciones {
  constructor() {
    this.partidosJugados = 0;
    this.ganados = 0;
    this.empatados = 0;
    this.perdidos = 0;
    this.golesFavor = 0;
    this.golesContra = 0;
    this.golDiferencia = 0;
    this.puntos = 0;
  }

  alCerrarActa(acta) {
    this.partidosJugados++;
    this.golesFavor += acta.golesLocal;
    this.golesContra += acta.golesVisitante;
    this.golDiferencia = this.golesFavor - this.golesContra;
    if (acta.golesLocal > acta.golesVisitante) this.ganados++;
    else if (acta.golesLocal === acta.golesVisitante) this.empatados++;
    else this.perdidos++;
    this.puntos = this.calcularPuntos();
  }

  calcularPuntos() {
    return this.ganados * 3 + this.empatados;
  }
}

class CredencialQR {
  constructor(idCredencial, hashCriptografico) {
    this.idCredencial = idCredencial;
    this.hashCriptografico = hashCriptografico;
    this.vigente = true;
  }

  validarQR(hash) {
    return this.vigente && this.hashCriptografico === hash;
  }

  bloquear() {
    this.vigente = false;
  }
}

class Sancion {
  constructor(credencialObjetivo) {
    this.credencialObjetivo = credencialObjetivo;
    this.motivo = "Sin novedad";
    this.partidosSuspension = 0;
    this.multaAsociada = 0;
    this.estado = "Activa";
  }

  alCerrarActa(acta) {
    const amarillas = acta.eventos.filter((e) => e.tipo === "AMARILLA").length;
    const rojaDirecta = acta.eventos.some((e) => e.tipo === "ROJA");
    if (rojaDirecta || amarillas >= 3) {
      this.motivo = rojaDirecta ? "Tarjeta roja directa" : "Acumulacion de 3 amarillas";
      this.partidosSuspension = rojaDirecta ? 2 : 1;
      this.multaAsociada = rojaDirecta ? 10 : 5;
      this.aplicarSancion();
    }
  }

  aplicarSancion() {
    this.estado = "Suspendido";
    if (this.credencialObjetivo) this.credencialObjetivo.bloquear();
  }
}

class Arbitro {
  constructor(idArbitro, nombre, tarifaPorPartido = 15) {
    this.idArbitro = idArbitro;
    this.nombre = nombre;
    this.tarifaPorPartido = tarifaPorPartido;
  }

  calcularHonorarios() {
    return this.tarifaPorPartido;
  }
}

class Pago {
  constructor(arbitro) {
    this.arbitro = arbitro;
    this.concepto = "";
    this.monto = 0;
    this.estado = "Pendiente";
  }

  alCerrarActa(acta) {
    this.concepto = `Arbitraje acta #${acta.idActa}`;
    this.monto = this.arbitro ? this.arbitro.calcularHonorarios() : 15;
    this.estado = "Generado";
  }
}

class Auditoria {
  constructor() {
    this.bitacora = [];
  }

  alCerrarActa(acta) {
    this.registrarEvento(
      "VOCAL",
      `Cierre acta #${acta.idActa} (${acta.equipoLocal} ${acta.golesLocal}-${acta.golesVisitante} ${acta.equipoVisitante})`
    );
  }

  registrarEvento(usuario, accion) {
    this.bitacora.push(`${new Date().toISOString()} | ${usuario} | ${accion}`);
  }
}

module.exports = { TablaPosiciones, CredencialQR, Sancion, Arbitro, Pago, Auditoria };
