const boardElement = document.querySelector("#board");
const turnDot = document.querySelector("#turn-dot");
const turnName = document.querySelector("#turn-name");
const phaseBadge = document.querySelector("#phase-badge");
const gameMessage = document.querySelector("#game-message");
const blueCount = document.querySelector("#blue-count");
const redCount = document.querySelector("#red-count");
const restartButton = document.querySelector("#restart-button");
const winnerDialog = document.querySelector("#winner-dialog");
const winnerMessage = document.querySelector("#winner-message");
const dialogRestartButton = document.querySelector("#dialog-restart-button");
const dialogCloseButton = document.querySelector("#dialog-close-button");

const playerNames = { 1: "Joueur 1", 2: "Joueur 2" };
const winningLines = [
  [0, 1, 2], [3, 4, 5], [6, 7, 8],
  [0, 3, 6], [1, 4, 7], [2, 5, 8],
  [0, 4, 8], [2, 4, 6],
];

let board;
let currentPlayer;
let placedCount;
let selectedCell;
let winner;

function resetGame() {
  if (winnerDialog.open) winnerDialog.close();
  board = Array(9).fill(0);
  currentPlayer = 1;
  placedCount = 0;
  selectedCell = null;
  winner = 0;
  render();
}

function isMovementPhase() {
  return placedCount === 6;
}

function hasWon(player) {
  return winningLines.some((line) => line.every((cell) => board[cell] === player));
}

function isAdjacent(first, second) {
  const rowDistance = Math.abs(Math.floor(first / 3) - Math.floor(second / 3));
  const columnDistance = Math.abs((first % 3) - (second % 3));
  return rowDistance + columnDistance === 1;
}

function handleCellClick(index) {
  if (winner) return;

  if (!isMovementPhase()) {
    if (board[index] !== 0) return;
    board[index] = currentPlayer;
    placedCount += 1;
    if (hasWon(currentPlayer)) {
      winner = currentPlayer;
    } else {
      currentPlayer = currentPlayer === 1 ? 2 : 1;
    }
    render();
    if (winner) {
      winnerMessage.textContent = `${playerNames[winner]} remporte la partie.`;
      winnerDialog.showModal();
    }
    return;
  }

  if (selectedCell === null) {
    if (board[index] === currentPlayer) selectedCell = index;
    render();
    return;
  }

  if (board[index] === currentPlayer) {
    selectedCell = index;
    render();
    return;
  }

  if (board[index] === 0 && isAdjacent(selectedCell, index)) {
    board[index] = currentPlayer;
    board[selectedCell] = 0;
    selectedCell = null;
    if (hasWon(currentPlayer)) {
      winner = currentPlayer;
    } else {
      currentPlayer = currentPlayer === 1 ? 2 : 1;
    }
    render();
    if (winner) {
      winnerMessage.textContent = `${playerNames[winner]} remporte la partie.`;
      winnerDialog.showModal();
    }
  }
}

function render() {
  boardElement.replaceChildren();

  board.forEach((piece, index) => {
    const cell = document.createElement("button");
    const row = Math.floor(index / 3) + 1;
    const column = (index % 3) + 1;
    cell.className = "cell";
    cell.type = "button";
    cell.setAttribute("aria-label", `Ligne ${row}, colonne ${column}${piece ? `, pion de ${playerNames[piece]}` : ", case libre"}`);
    cell.setAttribute("aria-pressed", String(selectedCell === index));
    if (selectedCell === index) cell.classList.add("selected");
    if (selectedCell !== null && piece === 0 && isAdjacent(selectedCell, index)) {
      cell.classList.add("legal-target");
    }
    if (piece) {
      const pieceElement = document.createElement("span");
      pieceElement.className = `piece ${piece === 1 ? "blue" : "red"}`;
      pieceElement.setAttribute("aria-hidden", "true");
      cell.append(pieceElement);
    }
    cell.addEventListener("click", () => handleCellClick(index));
    boardElement.append(cell);
  });

  turnDot.className = `turn-dot ${currentPlayer === 1 ? "blue" : "red"}`;
  turnName.textContent = playerNames[currentPlayer];
  phaseBadge.textContent = isMovementPhase() ? "DÉPLACEMENT" : "PLACEMENT";
  blueCount.textContent = isMovementPhase() ? "3 pions" : `${3 - Math.ceil(placedCount / 2)} à poser`;
  redCount.textContent = isMovementPhase() ? "3 pions" : `${3 - Math.floor(placedCount / 2)} à poser`;

  if (winner) {
    turnName.textContent = `${playerNames[winner]} gagne !`;
    turnDot.className = `turn-dot ${winner === 1 ? "blue" : "red"}`;
    phaseBadge.textContent = "VICTOIRE";
    gameMessage.textContent = "Bien joué ! Lancez une nouvelle partie pour rejouer.";
  } else if (isMovementPhase()) {
    gameMessage.textContent = selectedCell === null
      ? "Sélectionnez un de vos pions, puis une case vide adjacente."
      : "Choisissez une case vide voisine pour déplacer votre pion.";
  } else {
    gameMessage.textContent = "Choisissez une case libre pour poser votre pion.";
  }
}

restartButton.addEventListener("click", resetGame);
dialogRestartButton.addEventListener("click", resetGame);
dialogCloseButton.addEventListener("click", () => winnerDialog.close());
resetGame();
