
using assigned.Contracts;
using assigned.Domain;

using Microsoft.EntityFrameworkCore;

namespace assigned.Persistence;

public class EducationRepository : IEducationRepository
{
    private readonly ApplicationDbContext _db;

    public EducationRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Education?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Educations
            .Include(x => x.Resume)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Education>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Educations
            .AsNoTracking()
            .Include(x => x.Resume)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Education education, CancellationToken cancellationToken)
    {
        _db.Educations.Add(education);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Education education, CancellationToken cancellationToken)
    {
        _db.Educations.Update(education);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Education education, CancellationToken cancellationToken)
    {
        _db.Educations.Remove(education);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
