CREATE TABLE IF NOT EXISTS `borrow` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `bookid` int(11) NOT NULL,
  `customerid` int(11) NOT NULL,
  `borrowtime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `returntime` datetime NOT NULL,
  `actualreturntime` datetime DEFAULT NULL,
  `status` int(1) NOT NULL DEFAULT '1' COMMENT '1:借阅中,2:已归还,3:逾期',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;