<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/struts-tags" prefix="s" %>
<html>
<head>
<title>Country Province Example</title>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script>
function loadProvinces() {
    var cid = $("#country").val();
    $.ajax({
        url: "getProvinces?countryId=" + cid,
        type: "GET",
        success: function(data) {
            $("#province").empty();
            $.each(data, function(i, province) {
                $("#province").append("<option value='" + province.id + "'>" + province.name + "</option>");
            });
        }
    });
}
</script>
</head>
<body>
    <h2>Select Country and Province</h2>
    <form>
        Country:
       <select id="country" onchange="loadProvinces()">
           <!-- Default option -->
           <option value="">-- Select Country --</option>

           <!-- Dynamic list from Struts -->
           <s:iterator value="countries">
               <option value="<s:property value='id'/>">
                   <s:property value="name"/>
               </option>
           </s:iterator>
       </select>


        Province:
        <select id="province"></select>
    </form>


</body>
</html>
