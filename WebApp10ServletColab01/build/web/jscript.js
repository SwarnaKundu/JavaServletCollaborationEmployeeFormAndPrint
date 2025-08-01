function keyChecker()
{
    var chcode=event.keyCode;
    if(chcode<48 || chcode>57) event.returnValue= false;
}
function initDOJ()
{
    cdate=new Date();
    d=cdate.getDate();
    if(d<10) d="0"+d;
    m=cdate.getMonth()+1;
    if(m<10) m="0"+m;
    y=cdate.getYear()+1900;
    dtstr= y+"-"+m+"-"+d;
    document.getElementById("doj").value=dtstr;
}

