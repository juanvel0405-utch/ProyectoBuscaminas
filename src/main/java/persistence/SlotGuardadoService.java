package persistence;

import celda.TableroBuscaminas;

import java.sql.SQLException;
import java.util.List;

public class SlotGuardadoService {
    
    private SlotGuardadoDAO slotDAO;
    
    public SlotGuardadoService() {
        this.slotDAO = new SlotGuardadoDAO();
    }
    

    public void guardarEnSlot(int slotId, String nombrePartida, String nombreJugador, TableroBuscaminas tablero) throws Exception {
        try {
            slotDAO.guardarEnSlot(slotId, nombrePartida, nombreJugador, tablero);
        } catch (SQLException e) {
            throw new Exception("Error al guardar en slot " + slotId + ": " + e.getMessage(), e);
        }
    }
    

    public TableroBuscaminas cargarDesdeSlot(int slotId) throws Exception {
        try {
            return slotDAO.cargarDesdeSlot(slotId);
        } catch (SQLException e) {
            throw new Exception("Error al cargar desde slot " + slotId + ": " + e.getMessage(), e);
        }
    }
    

    public List<SlotGuardadoDAO.SlotInfo> obtenerInfoSlots() throws Exception {
        try {
            return slotDAO.obtenerInfoSlots();
        } catch (SQLException e) {
            throw new Exception("Error al obtener información de slots: " + e.getMessage(), e);
        }
    }
    

    public boolean slotEstaOcupado(int slotId) throws Exception {
        try {
            return slotDAO.slotEstaOcupado(slotId);
        } catch (SQLException e) {
            throw new Exception("Error al verificar slot " + slotId + ": " + e.getMessage(), e);
        }
    }
    

    public void limpiarSlot(int slotId) throws Exception {
        try {
            slotDAO.limpiarSlot(slotId);
        } catch (SQLException e) {
            throw new Exception("Error al limpiar slot " + slotId + ": " + e.getMessage(), e);
        }
    }
    

    public boolean isDatabaseAvailable() {
        return DatabaseManager.getInstance().isDatabaseAvailable();
    }
}

