const { Equipo, Partido } = require("./modelos");

class EstrategiaFixture {
  generarFixture(_equipos, _jornada) {
    throw new Error("Metodo generarFixture() debe ser implementado.");
  }
  obtenerCriteriosDesempate() {
    throw new Error("Metodo obtenerCriteriosDesempate() debe ser implementado.");
  }
}

class EstrategiaRoundRobin extends EstrategiaFixture {
  constructor() {
    super();
    this.maxEquiposPermitidos = 32;
  }

  generarFixture(equipos, jornada) {
    if (!Array.isArray(equipos) || equipos.length < 2) {
      throw new Error("Se requieren al menos 2 equipos.");
    }
    if (equipos.length > this.maxEquiposPermitidos) {
      throw new Error("Maximo 32 equipos permitidos en Round Robin (RF-10).");
    }
    const lista = [...equipos];
    if (lista.length % 2 !== 0) {
      lista.push(new Equipo(0, "DESCANSA", "-", "Bye"));
    }
    for (let r = 1; r < jornada.numeroJornada; r++) {
      const ultimo = lista.pop();
      lista.splice(1, 0, ultimo);
    }
    const partidos = [];
    let id = 1;
    for (let i = 0; i < lista.length / 2; i++) {
      const local = lista[i];
      const visitante = lista[lista.length - 1 - i];
      if (local.idEquipo !== 0 && visitante.idEquipo !== 0) {
        partidos.push(new Partido(id++, local, visitante));
      }
    }
    return partidos;
  }

  obtenerCriteriosDesempate() {
    return ["Diferencia de goles", "Goles a favor", "Fair Play"];
  }
}

class EstrategiaEliminacionDirecta extends EstrategiaFixture {
  generarFixture(equipos, _jornada) {
    const partidos = [];
    let id = 1;
    for (let i = 0; i + 1 < equipos.length; i += 2) {
      partidos.push(new Partido(id++, equipos[i], equipos[i + 1]));
    }
    return partidos;
  }

  obtenerCriteriosDesempate() {
    return ["Tiempo extra", "Tanda de penales"];
  }
}

class EstrategiaGruposPlayoffs extends EstrategiaFixture {
  constructor(cantidadGrupos = 2) {
    super();
    this.cantidadGrupos = Math.max(1, cantidadGrupos);
  }

  generarFixture(equipos, _jornada) {
    const partidos = [];
    let id = 1;
    for (let g = 0; g < this.cantidadGrupos; g++) {
      const grupo = equipos.filter((_, idx) => idx % this.cantidadGrupos === g);
      for (let i = 0; i + 1 < grupo.length; i += 2) {
        partidos.push(new Partido(id++, grupo[i], grupo[i + 1]));
      }
    }
    return partidos;
  }

  obtenerCriteriosDesempate() {
    return ["Puntos en grupo", "Diferencia de goles", "Playoffs"];
  }
}

class Jornada {
  constructor(idJornada, numeroJornada, estrategia) {
    this.idJornada = idJornada;
    this.numeroJornada = numeroJornada;
    this.estrategia = estrategia;
  }

  setEstrategia(estrategia) {
    this.estrategia = estrategia;
  }

  generarFixture(equipos) {
    if (!this.estrategia) {
      throw new Error("Debe asignar una estrategia de fixture.");
    }
    return this.estrategia.generarFixture(equipos, this);
  }
}

module.exports = {
  EstrategiaFixture,
  EstrategiaRoundRobin,
  EstrategiaEliminacionDirecta,
  EstrategiaGruposPlayoffs,
  Jornada,
};
