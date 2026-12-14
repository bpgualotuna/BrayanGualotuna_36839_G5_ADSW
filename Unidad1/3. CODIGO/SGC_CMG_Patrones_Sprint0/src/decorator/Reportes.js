class ReporteEjecutivo {
  constructor(idReporte, nombreCampeonato) {
    this.idReporte = idReporte;
    this.nombreCampeonato = nombreCampeonato;
    this.fechaGeneracion = new Date().toISOString();
  }

  construirContenido() {
    return (
      `REPORTE EJECUTIVO SGC-CMG #${this.idReporte}\n` +
      `Campeonato: ${this.nombreCampeonato}\n` +
      `Fecha: ${this.fechaGeneracion}\n`
    );
  }

  exportar() {
    return Buffer.from(this.construirContenido(), "utf8");
  }
}

class DecoradorReporte {
  constructor(reporteEnvuelto) {
    this.reporteEnvuelto = reporteEnvuelto;
  }

  construirContenido() {
    return this.reporteEnvuelto.construirContenido();
  }

  exportar() {
    return this.reporteEnvuelto.exportar();
  }
}

class DecoradorSeccionDeportiva extends DecoradorReporte {
  constructor(reporte, tabla, sancion, incluirGoleadores = true, incluirInhabilitados = true) {
    super(reporte);
    this.tabla = tabla;
    this.sancion = sancion;
    this.incluirGoleadores = incluirGoleadores;
    this.incluirInhabilitados = incluirInhabilitados;
  }

  construirContenido() {
    let txt = super.construirContenido();
    txt += `[Seccion Deportiva - RF-26]\n`;
    txt += ` - Puntos acumulados: ${this.tabla.puntos} | GD: ${this.tabla.golDiferencia}\n`;
    if (this.incluirGoleadores) txt += ` - Goleadores: registrados en actas oficiales\n`;
    if (this.incluirInhabilitados) {
      txt += ` - Estado disciplinario: ${this.sancion.estado} (${this.sancion.motivo})\n`;
    }
    return txt;
  }
}

class DecoradorSeccionContable extends DecoradorReporte {
  constructor(reporte, pago, sancion, incluirMultas = true) {
    super(reporte);
    this.pago = pago;
    this.sancion = sancion;
    this.incluirMultas = incluirMultas;
  }

  construirContenido() {
    let txt = super.construirContenido();
    txt += `[Seccion Contable - RF-27]\n`;
    txt += ` - Arbitraje: $${this.pago.monto} (${this.pago.estado})\n`;
    if (this.incluirMultas) txt += ` - Multas registradas: $${this.sancion.multaAsociada}\n`;
    return txt;
  }
}

class DecoradorFormatoExportacion extends DecoradorReporte {
  constructor(reporte, formato = "PDF") {
    super(reporte);
    this.formato = formato.toUpperCase();
  }

  exportar() {
    const contenido = this.construirContenido();
    if (this.formato === "CSV") {
      return Buffer.from(`linea\n${contenido.replace(/\n/g, ";")}`, "utf8");
    }
    return Buffer.from(`%PDF-SGC-CMG\n${contenido}`, "utf8");
  }
}

module.exports = {
  ReporteEjecutivo,
  DecoradorReporte,
  DecoradorSeccionDeportiva,
  DecoradorSeccionContable,
  DecoradorFormatoExportacion,
};
