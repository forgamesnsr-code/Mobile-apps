<?php
// Сохранение обращений в data/messages.txt
header('Content-Type: application/json; charset=utf-8');
if ($_SERVER['REQUEST_METHOD'] !== 'POST') { http_response_code(405); echo json_encode(['ok'=>false,'error'=>'Нужен POST-запрос']); exit; }
$clean = function ($s, $max) {
  $s = trim(preg_replace('/\s+/u', ' ', strip_tags((string)$s)));
  return mb_substr($s, 0, $max, 'UTF-8');
};
$name = $clean($_POST['name'] ?? '', 40);
$text = $clean($_POST['text'] ?? '', 500);
if ($name === '' || $text === '') { http_response_code(400); echo json_encode(['ok'=>false,'error'=>'Заполните имя и сообщение']); exit; }
$line = date('d.m.Y H:i') . '|' . str_replace('|', '/', $name) . '|' . str_replace('|', '/', $text) . PHP_EOL;
$file = __DIR__ . '/../data/messages.txt';
if (file_put_contents($file, $line, FILE_APPEND | LOCK_EX) === false) {
  http_response_code(500); echo json_encode(['ok'=>false,'error'=>'Не удалось записать файл. Проверьте права на папку data']); exit;
}
echo json_encode(['ok'=>true]);
