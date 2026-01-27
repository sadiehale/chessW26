package chess;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

/**
 * Represents a single chess piece
 * <p>
 * Note: You can add to this class, but you may not alter
 * signature of the existing methods.
 */
public class ChessPiece {
    @Override
    public String toString() {
        return "ChessPiece{" +
                "color=" + color +
                ", type=" + type +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ChessPiece that = (ChessPiece) o;
        return color == that.color && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, type);
    }

    private final ChessGame.TeamColor color;
    private final ChessPiece.PieceType type;
    public ChessPiece(ChessGame.TeamColor pieceColor, ChessPiece.PieceType type) {
        this.color = pieceColor;
        this.type = type;
    }

    /**
     * The various different chess piece options
     */
    public enum PieceType {
        KING,
        QUEEN,
        BISHOP,
        KNIGHT,
        ROOK,
        PAWN
    }

    /**
     * @return Which team this chess piece belongs to
     */
    public ChessGame.TeamColor getTeamColor() {
        return color;
    }

    /**
     * @return which type of chess piece this piece is
     */
    public PieceType getPieceType() {
        return type;
    }

    /**
     * Calculates all the positions a chess piece can move to
     * Does not take into account moves that are illegal due to leaving the king in
     * danger
     *
     * @return Collection of valid moves
     */
    public Collection<ChessMove> pieceMoves(ChessBoard board, ChessPosition myPosition) {
        Collection<ChessMove> moveOptions = new ArrayList<>();
        int row = myPosition.getRow();
        int col = myPosition.getColumn();
        if(getPieceType() == PieceType.KING){
            int[][] king = {{+1,0},{-1,0},{0,+1},{0,-1},{+1,+1},{+1,-1},{-1,+1},{-1,-1}};
            for(int[] option : king){
                int newRow = row + option[0];
                int newCol = col + option[1];
                if(inBounds(newRow, newCol)){
                    ChessPosition newPosition = new ChessPosition(newRow, newCol);
                    if (checkMove(newPosition,board)){
                        moveOptions.add(new ChessMove(myPosition, newPosition, null));
                    }
                }
            }
        }else if(getPieceType() == PieceType.KNIGHT){
            int[][] knight = {{+2, +1}, {+2, -1}, {-2, +1}, {-2, -1}, {+1, +2}, {+1, -2}, {-1, +2}, {-1, -2}};
            for(int[] option : knight){
                int newRow = row + option[0];
                int newCol = col + option[1];
                if(inBounds(newRow, newCol)){
                    ChessPosition newPosition = new ChessPosition(newRow, newCol);
                    if (checkMove(newPosition,board)){
                        moveOptions.add(new ChessMove(myPosition,newPosition, null));
                    }
                }
            }
        }else if(getPieceType() == PieceType.ROOK){
            int[][] rook = {{+1, 0}, {-1, 0}, {0, +1}, {0, -1}};
            for(int[] option : rook){
                int newRow = row;
                int newCol = col;
                while(true){
                    if(!inBounds(newRow,newCol)){
                        break;
                    }else{
                        newRow += option[0];
                        newCol += option[1];
                        ChessPosition newPosition = new ChessPosition(newRow,newCol);
                        if(checkMove(newPosition,board)){
                            moveOptions.add(new ChessMove(myPosition,newPosition,null));
                            if(board.getPiece(newPosition) != null){
                                break;
                            }
                        }else{
                            break;
                        }
                    }
                }
            }
        }else if(getPieceType() == PieceType.BISHOP){
            int[][] bishop = {{+1, +1}, {-1, +1}, {-1, +1}, {-1, -1}};
            for(int[] option : bishop){
                int newRow = row;
                int newCol = col;
                while(true){
                    if(!inBounds(newRow,newCol)){
                        break;
                    }else{
                        newRow += option[0];
                        newCol += option[1];
                        ChessPosition newPosition = new ChessPosition(newRow,newCol);
                        if(checkMove(newPosition,board)){
                            moveOptions.add(new ChessMove(myPosition,newPosition,null));
                            if(board.getPiece(newPosition) != null){
                                break;
                            }
                        }else{
                            break;
                        }
                    }
                }
            }
        }else if(getPieceType() == PieceType.QUEEN){
            int[][] queen = {{+1, 0}, {-1, 0}, {0, +1}, {0, -1}, {+1, +1}, {-1, +1}, {-1, +1}, {-1, -1}};
            for(int[] option : queen){
                int newRow = row;
                int newCol = col;
                while(true){
                    if(!inBounds(newRow,newCol)){
                        break;
                    }else{
                        newRow += option[0];
                        newCol += option[1];
                        ChessPosition newPosition = new ChessPosition(newRow,newCol);
                        if(checkMove(newPosition,board)){
                            moveOptions.add(new ChessMove(myPosition,newPosition,null));
                            if(board.getPiece(newPosition) != null){
                                break;
                            }
                        }else{
                            break;
                        }
                    }
                }
            }
        }else if(getPieceType() == PieceType.PAWN){
            int[][] pawn;
            int[][] pawn_capt;
            if(board.getPiece(myPosition).color == ChessGame.TeamColor.WHITE){
                pawn_capt = new int[][] {{+1,+1},{+1,-1}};
                if(row == 2){
                    pawn = new int[][] {{+1,0},{+2,0}};
                }else{
                    pawn = new int[][] {{+1,0}};
                }
            }else{
                pawn_capt = new int[][] {{-1,-1},{-1,+1}};
                if(row == 7){
                    pawn = new int[][] {{-1,0},{-2,0}};
                }else{
                    pawn = new int[][] {{-1,0}};
                }
            }
            for (int[] option : pawn){
                int newRow = row + option[0];
                int newCol = col + option[1];
                if(inBounds(newRow, newCol)){
                    ChessPosition newPosition = new ChessPosition(newRow, newCol);
                    if (board.getPiece(newPosition) == null) {
                        if ((newRow == 8 && board.getPiece(myPosition).color == ChessGame.TeamColor.WHITE) || (newRow == 1 && board.getPiece(newPosition).color == ChessGame.TeamColor.BLACK)) {
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.QUEEN));
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.ROOK));
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.BISHOP));
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.KNIGHT));
                        } else {
                            moveOptions.add(new ChessMove(myPosition, newPosition, null));
                        }
                    }else{
                        break;
                    }
                }
            }
            for(int[] option: pawn_capt){
                int newRow = row + option[0];
                int newCol = col + option[1];
                if (inBounds(newRow, newCol)){
                    ChessPosition newPosition = new ChessPosition(newRow,newCol);
                    if(board.getPiece(newPosition) != null && board.getPiece(newPosition).color != this.color){
                        if ((newRow == 8 && board.getPiece(myPosition).color == ChessGame.TeamColor.WHITE) || (newRow == 1 && board.getPiece(newPosition).color == ChessGame.TeamColor.BLACK)) {
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.QUEEN));
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.ROOK));
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.BISHOP));
                            moveOptions.add(new ChessMove(myPosition, newPosition, PieceType.KNIGHT));
                        } else {
                            moveOptions.add(new ChessMove(myPosition, newPosition, null));
                        }
                    }
                }
            }
        }
        return moveOptions;
    }

    public boolean inBounds(int row, int col){
        return row >=1 && row <=8 && col >=1 && col <=8;
    }
    public boolean checkMove(ChessPosition pos, ChessBoard board){
        int row = pos.getRow();
        int col = pos.getColumn();
        if(!inBounds(row, col)){
            return false;
        }else{
            ChessPiece checkPos = board.getPiece(pos);
            return checkPos == null || checkPos.color != this.color;
        }
    }
}