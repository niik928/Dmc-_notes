function CheckForEmpty(id, divId, errorMessage) {
  var refTotxtBox = document.getElementById(id);
  var refToerrorDiv = document.getElementById(divId);

  if (refTotxtBox.value == "") {
    refToerrorDiv.innerText = errorMessage;
  } else {
    refToerrorDiv.innerText = "";
    console.log(refTotxtBox.value);
  }
}
