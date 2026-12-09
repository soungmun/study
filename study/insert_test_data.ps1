$url = "http://localhost:8080/api/hr"

$emps = @(
  @{empNo="EMP001";empNm="김철수";deptCd="DEPT001";deptNm="개발팀";posCd="POS03";posNm="과장";email="kim@example.com";phone="010-1234-5678";hireDate="2020-03-02";status="재직"},
  @{empNo="EMP002";empNm="이영희";deptCd="DEPT002";deptNm="영업팀";posCd="POS02";posNm="대리";email="lee@example.com";phone="010-2345-6789";hireDate="2022-01-10";status="재직"},
  @{empNo="EMP003";empNm="박민준";deptCd="DEPT001";deptNm="개발팀";posCd="POS01";posNm="사원";email="park@example.com";phone="010-3456-7890";hireDate="2024-05-20";status="재직"},
  @{empNo="EMP004";empNm="최지은";deptCd="DEPT003";deptNm="인사팀";posCd="POS04";posNm="차장";email="choi@example.com";phone="010-4567-8901";hireDate="2018-09-01";status="재직"},
  @{empNo="EMP005";empNm="정수현";deptCd="DEPT004";deptNm="재무팀";posCd="POS05";posNm="부장";email="jung@example.com";phone="010-5678-9012";hireDate="2015-02-16";status="재직"}
)
Write-Host '=== 사원 삽입 ==='
foreach ($e in $emps) {
  $json = $e | ConvertTo-Json -Compress
  $bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
  $r = Invoke-RestMethod -Method POST -Uri "$url/emp/save" -ContentType "application/json; charset=utf-8" -Body $bytes
  Write-Host "  $($r.empNo) $($r.empNm) OK"
}

$atts = @(
  @{empNo="EMP001";workDate="2026-12-02";inTime="09:00:00";outTime="18:00:00";attendType="정상";note=""},
  @{empNo="EMP001";workDate="2026-12-03";inTime="09:15:00";outTime="18:00:00";attendType="지각";note="버스 지연"},
  @{empNo="EMP001";workDate="2026-12-04";inTime="09:00:00";outTime="18:00:00";attendType="정상";note=""},
  @{empNo="EMP001";workDate="2026-12-05";inTime="09:00:00";outTime="15:30:00";attendType="조퇴";note="병원 방문"},
  @{empNo="EMP001";workDate="2026-12-08";inTime="09:00:00";outTime="18:00:00";attendType="정상";note=""},
  @{empNo="EMP002";workDate="2026-12-02";inTime="08:50:00";outTime="18:10:00";attendType="정상";note=""},
  @{empNo="EMP002";workDate="2026-12-03";inTime="09:00:00";outTime="18:00:00";attendType="정상";note=""},
  @{empNo="EMP002";workDate="2026-12-04";attendType="결근";note="무단결근"},
  @{empNo="EMP003";workDate="2026-12-02";inTime="09:00:00";outTime="18:00:00";attendType="정상";note=""},
  @{empNo="EMP003";workDate="2026-12-03";inTime="09:00:00";outTime="18:00:00";attendType="정상";note=""}
)
Write-Host '=== 근태 삽입 ==='
foreach ($a in $atts) {
  $json = $a | ConvertTo-Json -Compress
  $bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
  $r = Invoke-RestMethod -Method POST -Uri "$url/att/save" -ContentType "application/json; charset=utf-8" -Body $bytes
  Write-Host "  $($r.empNo) $($r.workDate) $($r.attendType) OK"
}

$levs = @(
  @{empNo="EMP001";leaveType="연차";startDate="2026-12-10";endDate="2026-12-10";useDays=1.0;reason="개인 사유"},
  @{empNo="EMP002";leaveType="연차";startDate="2026-12-15";endDate="2026-12-17";useDays=3.0;reason="가족 여행"},
  @{empNo="EMP003";leaveType="반차";startDate="2026-12-11";endDate="2026-12-11";useDays=0.5;reason="병원 검진"},
  @{empNo="EMP004";leaveType="경조사";startDate="2026-12-20";endDate="2026-12-21";useDays=2.0;reason="결혼식"},
  @{empNo="EMP005";leaveType="병가";startDate="2026-12-05";endDate="2026-12-07";useDays=3.0;reason="독감"}
)
Write-Host '=== 휴가 삽입 ==='
foreach ($l in $levs) {
  $json = $l | ConvertTo-Json -Compress
  $bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
  $r = Invoke-RestMethod -Method POST -Uri "$url/lev/apply" -ContentType "application/json; charset=utf-8" -Body $bytes
  Write-Host "  $($r.empNo) $($r.leaveType) $($r.status) OK"
}

Write-Host '=== 휴가 승인/반려 ==='
$r1 = Invoke-RestMethod -Method PUT -Uri "$url/lev/approve/1?approverNo=EMP004"
Write-Host "  ID=1 -> $($r1.status)"
$r2 = Invoke-RestMethod -Method PUT -Uri "$url/lev/approve/3?approverNo=EMP004"
Write-Host "  ID=3 -> $($r2.status)"
$r3 = Invoke-RestMethod -Method PUT -Uri "$url/lev/reject/5?approverNo=EMP004"
Write-Host "  ID=5 -> $($r3.status)"

$pays = @(
  @{empNo="EMP001";payYm="2026-11";basePay=4500000;allowance=300000;deduction=450000;payDate="2026-11-25"},
  @{empNo="EMP002";payYm="2026-11";basePay=3200000;allowance=200000;deduction=320000;payDate="2026-11-25"},
  @{empNo="EMP003";payYm="2026-11";basePay=2800000;allowance=150000;deduction=280000;payDate="2026-11-25"},
  @{empNo="EMP004";payYm="2026-11";basePay=5500000;allowance=500000;deduction=600000;payDate="2026-11-25"},
  @{empNo="EMP005";payYm="2026-11";basePay=6500000;allowance=700000;deduction=750000;payDate="2026-11-25"},
  @{empNo="EMP001";payYm="2026-12";basePay=4500000;allowance=300000;deduction=450000;payDate="2026-12-25"},
  @{empNo="EMP002";payYm="2026-12";basePay=3200000;allowance=200000;deduction=320000;payDate="2026-12-25"}
)
Write-Host '=== 급여 삽입 ==='
foreach ($p in $pays) {
  $json = $p | ConvertTo-Json -Compress
  $bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
  $r = Invoke-RestMethod -Method POST -Uri "$url/pay/save" -ContentType "application/json; charset=utf-8" -Body $bytes
  Write-Host "  $($r.empNo) $($r.payYm) $($r.netPay)원 OK"
}
Write-Host '완료'