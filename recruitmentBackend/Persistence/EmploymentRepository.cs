
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class EmploymentRepository : IEmploymentRepository
{
    private readonly ApplicationDbContext _db;

    public EmploymentRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Employment?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Employments
            .Include(x => x.Offer)
            .Include(x => x.Candidate)
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Employment>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Employments
            .AsNoTracking()
            .Include(x => x.Offer)
            .Include(x => x.Candidate)
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Employment employment, CancellationToken cancellationToken)
    {
        _db.Employments.Add(employment);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Employment employment, CancellationToken cancellationToken)
    {
        _db.Employments.Update(employment);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Employment employment, CancellationToken cancellationToken)
    {
        _db.Employments.Remove(employment);
        await _db.SaveChangesAsync(cancellationToken);
    }

}
