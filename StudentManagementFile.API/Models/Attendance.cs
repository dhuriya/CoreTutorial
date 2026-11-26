using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Threading.Tasks;

namespace StudentManagementFile.API.Models
{
    public class Attendance
    {
        public int Id { get; set; }
        [Required]
        [Range(1, int.MaxValue, ErrorMessage = "StudentId must be a positive integer.")]
        public int StudentId { get; set; }
        [Required]
        public DateTime Date { get; set; }
        [Required]
        [RegularExpression("^(Present|Absent|Late|Leave)$", 
            ErrorMessage = "Status sirf Present, Absent, Late, ya Leave hona chahiye")]
        public string Status { get; set; } = "Present";

        [StringLength(200)]
        public string? Remarks { get; set; }
    }
}